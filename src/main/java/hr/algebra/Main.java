package hr.algebra;

import hr.algebra.data.CleaningLog;
import hr.algebra.data.Pep;
import hr.algebra.data.Status;
import hr.algebra.utils.PepHeaderParser;
import hr.algebra.utils.PepMapper;
import hr.algebra.utils.PepRepositoryFetcher;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;
import org.eclipse.jgit.api.Git;
import org.eclipse.jgit.api.errors.GitAPIException;
import org.eclipse.jgit.revwalk.RevCommit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Entry point of the PEP process analysis. */
public final class Main {

  private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

  private Main() {}

  /**
   * Runs the analysis.
   *
   * @param args command-line arguments (unused)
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

      long distinctAuthors =
          peps.stream().flatMap(pep -> pep.authors().stream()).distinct().count();
      LOGGER.info("{} distinct author names across {} PEPs", distinctAuthors, peps.size());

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
