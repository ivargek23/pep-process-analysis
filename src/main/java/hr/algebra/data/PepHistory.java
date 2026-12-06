package hr.algebra.data;

import hr.algebra.utils.PepHeaderParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.eclipse.jgit.diff.DiffEntry;
import org.eclipse.jgit.diff.DiffFormatter;
import org.eclipse.jgit.lib.ObjectReader;
import org.eclipse.jgit.lib.Repository;
import org.eclipse.jgit.revwalk.RevCommit;
import org.eclipse.jgit.revwalk.RevSort;
import org.eclipse.jgit.revwalk.RevWalk;
import org.eclipse.jgit.treewalk.AbstractTreeIterator;
import org.eclipse.jgit.treewalk.CanonicalTreeParser;
import org.eclipse.jgit.treewalk.EmptyTreeIterator;
import org.eclipse.jgit.util.io.DisabledOutputStream;

/** Reads the status history of every PEP from Git. */
public final class PepHistory {

  private static final Pattern PEP_FILE = Pattern.compile("(?:^|/)pep-(\\d{4})\\.(?:rst|txt)$");

  private PepHistory() {}

  /**
   * One change of the Status header of a PEP.
   *
   * @param pep PEP number
   * @param when commit time of the commit that introduced the status
   * @param status raw value of the Status header
   */
  public record StatusChange(int pep, Instant when, String status) {}

  /**
   * Walks the history from the pinned commit backwards and records every status change.
   *
   * @param repo the cloned repository
   * @param pinned the pinned commit; nothing newer is read
   * @return status changes, oldest first
   * @throws IOException if the repository cannot be read
   */
  public static List<StatusChange> statusChanges(Repository repo, RevCommit pinned)
      throws IOException {
    List<StatusChange> changes = new ArrayList<>();
    Map<Integer, String> lastStatus = new HashMap<>();

    try (RevWalk walk = new RevWalk(repo);
        ObjectReader reader = repo.newObjectReader();
        DiffFormatter diff = new DiffFormatter(DisabledOutputStream.INSTANCE)) {
      diff.setRepository(repo);
      walk.markStart(walk.parseCommit(pinned));
      walk.sort(RevSort.TOPO);
      walk.sort(RevSort.REVERSE, true);

      for (RevCommit commit : walk) {
        AbstractTreeIterator before =
            commit.getParentCount() == 0
                ? new EmptyTreeIterator()
                : new CanonicalTreeParser(
                    null, reader, walk.parseCommit(commit.getParent(0)).getTree());
        AbstractTreeIterator after = new CanonicalTreeParser(null, reader, commit.getTree());

        for (DiffEntry entry : diff.scan(before, after)) {
          Matcher file = PEP_FILE.matcher(entry.getNewPath());
          if (entry.getChangeType() == DiffEntry.ChangeType.DELETE || !file.find()) {
            continue;
          }

          int pep = Integer.parseInt(file.group(1));
          String text =
              new String(
                  repo.open(entry.getNewId().toObjectId()).getBytes(), StandardCharsets.UTF_8);
          String status = PepHeaderParser.parse(text).get("Status");
          if (status != null && !status.equals(lastStatus.get(pep))) {
            lastStatus.put(pep, status);
            changes.add(
                new StatusChange(pep, Instant.ofEpochSecond(commit.getCommitTime()), status));
          }
        }
      }
    }
    return changes;
  }
}
