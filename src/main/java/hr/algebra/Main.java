package hr.algebra;

import hr.algebra.data.CleaningLog;
import hr.algebra.data.Decision;
import hr.algebra.data.DecisionTimes;
import hr.algebra.data.Pep;
import hr.algebra.data.PepHistory;
import hr.algebra.data.Status;
import hr.algebra.data.Type;
import hr.algebra.utils.PepHeaderParser;
import hr.algebra.utils.PepMapper;
import hr.algebra.utils.PepRepositoryFetcher;
import org.eclipse.jgit.api.Git;
import org.eclipse.jgit.api.errors.GitAPIException;
import org.eclipse.jgit.lib.Repository;
import org.eclipse.jgit.revwalk.RevCommit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Path;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/** Entry point of the PEP process analysis. */
public final class Main {

  private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);
  private static final Instant GOVERNANCE_SPLIT = Instant.parse("2019-01-01T00:00:00Z");

  private Main() {}

  /**
   * Runs the analysis.
   *
   * @param args unused
   */
  public static void main(String[] args) {
    try (Git git = PepRepositoryFetcher.cloneRepository()) {
      LOGGER.info("PEP repository ready at {}", PepRepositoryFetcher.DIRECTORY.toAbsolutePath());

      Repository repo = git.getRepository();
      RevCommit commit = PepRepositoryFetcher.getPinnedCommit(repo);
      Map<String, String> files = PepRepositoryFetcher.readPepFiles(repo, commit);
      LOGGER.info("Read {} PEP files at {}", files.size(), commit.getName());

      CleaningLog log = new CleaningLog();
      List<Pep> peps = parsePeps(files, log);
      LOGGER.info("Parsed {} PEPs", peps.size());

      List<PepHistory.StatusChange> changes = PepHistory.statusChanges(repo, commit);
      LOGGER.info("{} status changes", changes.size());

      printStatusBreakdown(peps);
      printParticipation(peps);
      printYearlyTrends(peps);
      printDecisionTimes(peps, changes, log);
      printBulkStatusChanges(changes);
      printStandardsTrackOutcomes(peps, changes);
      printHistoryQuirks(changes);
      printCleaningSummary(log);

      log.writeCsv(Path.of("output", "cleaning.csv"));
    } catch (GitAPIException | IOException e) {
      throw new RuntimeException(e);
    }
  }

  /** Parses every PEP file's header, logging cleaning decisions as it goes. */
  private static List<Pep> parsePeps(Map<String, String> files, CleaningLog log) {
    return files.values().stream()
        .map(PepHeaderParser::parse)
        .map(fields -> PepMapper.toPep(fields, log))
        .flatMap(Optional::stream)
        .toList();
  }

  /** Groups a stream by key and counts occurrences, sorted by key. */
  private static <T, K extends Comparable<K>> Map<K, Long> countBy(
      Stream<T> stream, Function<T, K> key) {
    return stream.collect(Collectors.groupingBy(key, TreeMap::new, Collectors.counting()));
  }

  /** Formats a ratio as a percentage with one decimal place. */
  private static String rate(long numerator, long denominator) {
    return "%.1f".formatted(100.0 * numerator / denominator);
  }

  /** Logs how many PEPs fall into each status, overall and split by type. */
  private static void printStatusBreakdown(List<Pep> peps) {
    LOGGER.info("PEPs by status: {}", countBy(peps.stream(), Pep::status));

    Map<Type, Map<Status, Long>> byTypeAndStatus =
        peps.stream()
            .collect(
                Collectors.groupingBy(
                    Pep::type,
                    TreeMap::new,
                    Collectors.groupingBy(Pep::status, TreeMap::new, Collectors.counting())));
    byTypeAndStatus.forEach((type, counts) -> LOGGER.info("{}: {}", type, counts));
  }

  /** Logs author counts, the top 10 by number of PEPs, and how concentrated authorship is. */
  private static void printParticipation(List<Pep> peps) {
    Map<String, Long> pepsPerAuthor =
        countBy(peps.stream().flatMap(pep -> pep.authors().stream()), name -> name);

    List<Map.Entry<String, Long>> top =
        pepsPerAuthor.entrySet().stream()
            .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
            .limit(10)
            .toList();
    LOGGER.info("Top 10 authors by number of PEPs: {}", top);

    long authorsWithOnePep = pepsPerAuthor.values().stream().filter(count -> count == 1).count();
    long topTenSlots = top.stream().mapToLong(Map.Entry::getValue).sum();
    long allSlots = pepsPerAuthor.values().stream().mapToLong(Long::longValue).sum();
    LOGGER.info("{} of {} authors wrote exactly one PEP", authorsWithOnePep, pepsPerAuthor.size());
    LOGGER.info("Top 10 authors hold {} of {} author slots", topTenSlots, allSlots);
    LOGGER.info(
        "{} % of authors wrote exactly one PEP; top 10 hold {} % of slots",
        rate(authorsWithOnePep, pepsPerAuthor.size()), rate(topTenSlots, allSlots));

    long distinctAuthors = peps.stream().flatMap(pep -> pep.authors().stream()).distinct().count();
    LOGGER.info("{} distinct author names across {} PEPs", distinctAuthors, peps.size());
  }

  /** Logs PEPs and new authors per year, the before/after-2019 comparison, and pre-2000 PEPs. */
  private static void printYearlyTrends(List<Pep> peps) {
    LOGGER.info(
        "PEPs created per year: {}",
        countBy(peps.stream().flatMap(pep -> pep.created().stream()), LocalDate::getYear));

    Map<String, Integer> firstYear = new HashMap<>();
    peps.stream()
        .filter(pep -> pep.created().isPresent())
        .sorted(Comparator.comparing(pep -> pep.created().get()))
        .forEach(pep ->
            pep.authors()
                .forEach(name -> firstYear.putIfAbsent(name, pep.created().get().getYear())));
    Map<Integer, Long> newAuthorsPerYear = countBy(firstYear.values().stream(), year -> year);
    LOGGER.info("New authors per year (first PEP): {}", newAuthorsPerYear);

    double before = averageNewAuthors(newAuthorsPerYear, 2012, 2018);
    double after = averageNewAuthors(newAuthorsPerYear, 2019, 2025);
    LOGGER.info(
        "New authors per year: {} (2012-2018) vs {} (2019-2025)",
        "%.1f".formatted(before),
        "%.1f".formatted(after));

    peps.stream()
        .filter(pep -> pep.created().isPresent() && pep.created().get().getYear() < 2000)
        .forEach(pep ->
            LOGGER.info(
                "Created before 2000: PEP {} '{}' created {}",
                pep.number(),
                pep.title(),
                pep.created().get()));
  }

  private static double averageNewAuthors(Map<Integer, Long> newAuthorsPerYear, int from, int to) {
    return IntStream.rangeClosed(from, to)
        .mapToLong(year -> newAuthorsPerYear.getOrDefault(year, 0L))
        .average()
        .orElse(0);
  }

  /** Logs time-to-decision medians and the rejection rate, before and from 2019. */
  private static void printDecisionTimes(
      List<Pep> peps, List<PepHistory.StatusChange> changes, CleaningLog log) {
    List<Decision> decisions = DecisionTimes.decisions(peps, changes, log);
    for (boolean afterSplit : List.of(false, true)) {
      List<Decision> period =
          decisions.stream()
              .filter(d -> d.decidedOn().isBefore(GOVERNANCE_SPLIT) != afterSplit)
              .toList();
      String label = afterSplit ? "from" : "before";

      for (String outcome : List.of("accepted", "rejected", "withdrawn")) {
        List<Long> days =
            period.stream()
                .filter(d -> d.outcome().equals(outcome))
                .map(Decision::days)
                .sorted()
                .toList();
        LOGGER.info(
            "{} 2019: {} n={}, median {} days",
            label,
            outcome,
            days.size(),
            days.isEmpty() ? "-" : days.get(days.size() / 2));
      }

      long periodAccepted = countOutcome(period, "accepted");
      long periodRejected = countOutcome(period, "rejected");
      LOGGER.info(
          "{} 2019 rejection rate: {} % ({} of {})",
          label,
          rate(periodRejected, periodAccepted + periodRejected),
          periodRejected,
          periodAccepted + periodRejected);
    }
  }

  private static long countOutcome(List<Decision> decisions, String outcome) {
    return decisions.stream().filter(d -> d.outcome().equals(outcome)).count();
  }

  /** Logs the five biggest single-commit status changes, a sign of bulk cleanup commits. */
  private static void printBulkStatusChanges(List<PepHistory.StatusChange> changes) {
    countBy(changes.stream(), PepHistory.StatusChange::when).entrySet().stream()
        .sorted(Map.Entry.<Instant, Long>comparingByValue().reversed())
        .limit(5)
        .forEach(entry ->
            LOGGER.info("Bulk status change: {} PEPs at {}", entry.getValue(), entry.getKey()));
  }

  /** Logs how many Standards Track PEPs were accepted, rejected or withdrawn. */
  private static void printStandardsTrackOutcomes(
      List<Pep> peps, List<PepHistory.StatusChange> changes) {
    Map<Integer, List<PepHistory.StatusChange>> historyByPep =
        changes.stream().collect(Collectors.groupingBy(PepHistory.StatusChange::pep));
    Map<String, Long> outcomes =
        countBy(
            peps.stream()
                .filter(pep -> pep.type() == Type.STANDARDS_TRACK)
                .map(pep ->
                    DecisionTimes.outcomeOf(
                        pep, historyByPep.getOrDefault(pep.number(), List.of())))
                .filter(Objects::nonNull),
            outcome -> outcome);
    LOGGER.info("Standards Track outcomes: {}", outcomes);

    long acc = outcomes.getOrDefault("accepted", 0L);
    long rej = outcomes.getOrDefault("rejected", 0L);
    LOGGER.info(
        "Standards Track: {} accepted, {} rejected ({} %), {} withdrawn separately",
        acc, rej, rate(rej, acc + rej), outcomes.getOrDefault("withdrawn", 0L));
  }

  /** Logs how many status values needed the alias map, and which ones stayed unrecognised. */
  private static void printHistoryQuirks(List<PepHistory.StatusChange> changes) {
    long aliased =
        changes.stream()
            .filter(c ->
                Status.fromString(c.status())
                    .map(s -> !s.name().equalsIgnoreCase(c.status().strip()))
                    .orElse(false))
            .count();
    LOGGER.info("{} status changes read through the alias map", aliased);

    Map<String, Long> unknownStatuses =
        countBy(
            changes.stream().filter(change -> Status.fromString(change.status()).isEmpty()),
            PepHistory.StatusChange::status);
    LOGGER.info("Status values in the history outside the nine: {}", unknownStatuses);
  }

  /** Logs every cleaning rule that fired, how many records it affected, and a few examples. */
  private static void printCleaningSummary(CleaningLog log) {
    log.rules()
        .forEach((rule, numbers) ->
            LOGGER.info(
                "{}: {} PEPs, e.g. {}", rule, numbers.size(), numbers.stream().limit(5).toList()));
  }
}
