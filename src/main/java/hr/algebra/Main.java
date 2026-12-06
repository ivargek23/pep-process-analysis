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
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/** Entry point of the PEP process analysis. */
public final class Main {

  private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

  private Main() {}

  /**
   * Runs the analysis.
   *
   * @param args unused
   */
  public static void main(String[] args) {
    try (Git git = PepRepositoryFetcher.cloneRepository()) {
      LOGGER.info("PEP repository ready at {}", PepRepositoryFetcher.DIRECTORY.toAbsolutePath());

      RevCommit commit = PepRepositoryFetcher.getPinnedCommit(git.getRepository());
      Map<String, String> files = PepRepositoryFetcher.readPepFiles(git.getRepository(), commit);
      LOGGER.info("Read {} PEP files at {}", files.size(), commit.getName());

      CleaningLog log = new CleaningLog();
      List<Pep> peps =
          files.values().stream()
              .map(PepHeaderParser::parse)
              .map(fields -> PepMapper.toPep(fields, log))
              .flatMap(Optional::stream)
              .toList();
      LOGGER.info("Parsed {} PEPs", peps.size());

      Map<Status, Long> byStatus =
          peps.stream()
              .collect(Collectors.groupingBy(Pep::status, TreeMap::new, Collectors.counting()));
      LOGGER.info("PEPs by status: {}", byStatus);

      Map<Type, Map<Status, Long>> byTypeAndStatus =
          peps.stream()
              .collect(
                  Collectors.groupingBy(
                      Pep::type,
                      TreeMap::new,
                      Collectors.groupingBy(Pep::status, TreeMap::new, Collectors.counting())));
      byTypeAndStatus.forEach((type, counts) -> LOGGER.info("{}: {}", type, counts));

      Map<String, Long> pepsPerAuthor =
          peps.stream()
              .flatMap(pep -> pep.authors().stream())
              .collect(Collectors.groupingBy(name -> name, Collectors.counting()));

      List<Map.Entry<String, Long>> top =
          pepsPerAuthor.entrySet().stream()
              .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
              .limit(10)
              .toList();
      LOGGER.info("Top 10 authors by number of PEPs: {}", top);

      long authorsWithOnePep = pepsPerAuthor.values().stream().filter(count -> count == 1).count();
      LOGGER.info(
          "{} of {} authors wrote exactly one PEP", authorsWithOnePep, pepsPerAuthor.size());

      long topTenSlots = top.stream().mapToLong(Map.Entry::getValue).sum();
      long allSlots = pepsPerAuthor.values().stream().mapToLong(Long::longValue).sum();
      LOGGER.info("Top 10 authors hold {} of {} author slots", topTenSlots, allSlots);

      Map<Integer, Long> pepsPerYear =
          peps.stream()
              .flatMap(pep -> pep.created().stream())
              .collect(
                  Collectors.groupingBy(LocalDate::getYear, TreeMap::new, Collectors.counting()));
      LOGGER.info("PEPs created per year: {}", pepsPerYear);

      Map<String, Integer> firstYear = new HashMap<>();
      peps.stream()
          .filter(pep -> pep.created().isPresent())
          .sorted(Comparator.comparing(pep -> pep.created().get()))
          .forEach(pep ->
              pep.authors()
                  .forEach(name -> firstYear.putIfAbsent(name, pep.created().get().getYear())));
      Map<Integer, Long> newAuthorsPerYear =
          firstYear.values().stream()
              .collect(Collectors.groupingBy(year -> year, TreeMap::new, Collectors.counting()));
      LOGGER.info("New authors per year (first PEP): {}", newAuthorsPerYear);

      long distinctAuthors =
          peps.stream().flatMap(pep -> pep.authors().stream()).distinct().count();
      LOGGER.info("{} distinct author names across {} PEPs", distinctAuthors, peps.size());

      double before =
          IntStream.rangeClosed(2012, 2018)
              .mapToLong(year -> newAuthorsPerYear.getOrDefault(year, 0L))
              .average()
              .orElse(0);
      double after =
          IntStream.rangeClosed(2019, 2025)
              .mapToLong(year -> newAuthorsPerYear.getOrDefault(year, 0L))
              .average()
              .orElse(0);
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

      List<PepHistory.StatusChange> changes = PepHistory.statusChanges(git.getRepository(), commit);
      LOGGER.info("{} status changes", changes.size());

      List<Decision> decisions = DecisionTimes.decisions(peps, changes, log);
      Instant split = Instant.parse("2019-01-01T00:00:00Z");
      for (boolean afterSplit : List.of(false, true)) {
        List<Decision> period =
            decisions.stream().filter(d -> d.decidedOn().isBefore(split) != afterSplit).toList();
        for (String outcome : List.of("accepted", "rejected", "withdrawn")) {
          List<Long> days =
              period.stream()
                  .filter(d -> d.outcome().equals(outcome))
                  .map(Decision::days)
                  .sorted()
                  .toList();
          LOGGER.info(
              "{} 2019: {} n={}, median {} days",
              afterSplit ? "from" : "before",
              outcome,
              days.size(),
              days.isEmpty() ? "-" : days.get(days.size() / 2));
        }
      }

      changes.stream()
          .collect(Collectors.groupingBy(PepHistory.StatusChange::when, Collectors.counting()))
          .entrySet()
          .stream()
          .sorted(Map.Entry.<Instant, Long>comparingByValue().reversed())
          .limit(5)
          .forEach(entry ->
              LOGGER.info("Bulk status change: {} PEPs at {}", entry.getValue(), entry.getKey()));

      Map<Integer, List<PepHistory.StatusChange>> historyByPep =
          changes.stream().collect(Collectors.groupingBy(PepHistory.StatusChange::pep));
      Map<String, Long> outcomes =
          peps.stream()
              .filter(pep -> pep.type() == Type.STANDARDS_TRACK)
              .map(pep ->
                  DecisionTimes.outcomeOf(pep, historyByPep.getOrDefault(pep.number(), List.of())))
              .filter(Objects::nonNull)
              .collect(
                  Collectors.groupingBy(outcome -> outcome, TreeMap::new, Collectors.counting()));
      LOGGER.info("Standards Track outcomes: {}", outcomes);

      long acc = outcomes.getOrDefault("accepted", 0L);
      long rej = outcomes.getOrDefault("rejected", 0L);
      LOGGER.info(
          "Standards Track: {} accepted, {} rejected ({} %), {} withdrawn separately",
          acc,
          rej,
          "%.1f".formatted(100.0 * rej / (acc + rej)),
          outcomes.getOrDefault("withdrawn", 0L));

      long aliased =
          changes.stream()
              .filter(c ->
                  Status.fromString(c.status())
                      .map(s -> !s.name().equalsIgnoreCase(c.status().strip()))
                      .orElse(false))
              .count();
      LOGGER.info("{} status changes read through the alias map", aliased);
      Map<String, Long> unknownStatuses =
          changes.stream()
              .filter(change -> Status.fromString(change.status()).isEmpty())
              .collect(
                  Collectors.groupingBy(
                      PepHistory.StatusChange::status, TreeMap::new, Collectors.counting()));
      LOGGER.info("Status values in the history outside the nine: {}", unknownStatuses);
      log.rules()
          .forEach((rule, numbers) ->
              LOGGER.info(
                  "{}: {} PEPs, e.g. {}",
                  rule,
                  numbers.size(),
                  numbers.stream().limit(5).toList()));
      log.writeCsv(Path.of("output", "cleaning.csv"));
    } catch (GitAPIException | IOException e) {
      throw new RuntimeException(e);
    }
  }
}
