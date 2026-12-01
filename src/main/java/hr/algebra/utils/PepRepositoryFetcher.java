package hr.algebra.utils;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import org.eclipse.jgit.api.Git;
import org.eclipse.jgit.api.errors.GitAPIException;
import org.eclipse.jgit.lib.ObjectId;
import org.eclipse.jgit.lib.Repository;
import org.eclipse.jgit.revwalk.RevCommit;
import org.eclipse.jgit.revwalk.RevWalk;
import org.eclipse.jgit.treewalk.TreeWalk;

/** Clones from python/peps and reads it from pinned commit. */
public final class PepRepositoryFetcher {
  private PepRepositoryFetcher() {}

  private static final String REPO_URL = "https://github.com/python/peps";
  private static final String REGEX = "peps/pep-\\d{4}\\.(rst|txt)";

  public static final Path DIRECTORY = Path.of("data", "peps");
  public static final String PINNED_COMMIT_HASH = "d929e607cdfded60672595f809b2ad377ab9ee26";

  /**
   * Opens the local clone, cloning it with full history first if it does not exist.
   *
   * @return the opened repository
   * @throws GitAPIException if cloning fails
   * @throws IOException if an existing clone cannot be opened
   */
  public static Git cloneRepository() throws GitAPIException, IOException {
    if (Files.isDirectory(DIRECTORY.resolve(".git"))) {
      return Git.open(DIRECTORY.toFile());
    }
    return Git.cloneRepository().setURI(REPO_URL).setDirectory(DIRECTORY.toFile()).call();
  }

  /**
   * Reads every PEP file as it was at the given commit, not from the working tree.
   *
   * @param repository the opened PEP repository
   * @param commit the pinned commit
   * @return file path mapped to file content, sorted by path
   * @throws IOException if the repository cannot be read
   */
  public static Map<String, String> readPepFiles(Repository repository, RevCommit commit)
      throws IOException {
    Map<String, String> result = new HashMap<>();

    try (TreeWalk treeWalk = new TreeWalk(repository)) {
      treeWalk.addTree(commit.getTree());
      treeWalk.setRecursive(true);

      while (treeWalk.next()) {
        String path = treeWalk.getPathString();
        if (path.matches(REGEX)) {
          byte[] bytes = repository.open(treeWalk.getObjectId(0)).getBytes();
          result.put(path, new String(bytes, StandardCharsets.UTF_8));
        }
      }
    }
    return result;
  }

  /**
   * Resolves the pinned commit in the local clone.
   *
   * @param repository the opened PEP repository
   * @return the pinned commit
   * @throws IOException if the commit is missing or the repository cannot be read
   */
  public static RevCommit getPinnedCommit(Repository repository) throws IOException {
    try (RevWalk walk = new RevWalk(repository)) {
      return walk.parseCommit(ObjectId.fromString(PINNED_COMMIT_HASH));
    }
  }
}
