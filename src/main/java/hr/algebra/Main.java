package hr.algebra;

import hr.algebra.utils.PepRepositoryFetcher;
import java.io.IOException;
import java.util.Map;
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
    } catch (GitAPIException | IOException e) {
      throw new RuntimeException(e);
    }
  }
}
