package hr.algebra.data;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/** Collects every cleaning decision with the PEP numbers it affected. */
public final class CleaningLog {
  private final Map<String, List<Integer>> rules = new LinkedHashMap<>();

  /**
   * Records that a rule affected one PEP.
   *
   * @param rule description of the cleaning rule
   * @param pepNumber number of the affected PEP
   */
  public void recordLog(String rule, int pepNumber) {
    rules.computeIfAbsent(rule, r -> new ArrayList<>()).add(pepNumber);
  }

  /**
   * Returns all rules with the PEPs they affected.
   *
   * @return unmodifiable map from rule to PEP numbers
   */
  public Map<String, List<Integer>> rules() {
    return Collections.unmodifiableMap(rules);
  }

  /**
   * Writes one row per rule: rule, count, affected PEP numbers.
   *
   * @param file target CSV file, parent folders are created
   * @throws IOException if the file cannot be written
   */
  public void writeCsv(Path file) throws IOException {
    Files.createDirectories(file.getParent());
    List<String> lines = new ArrayList<>();
    lines.add("rule;count;peps");
    rules.forEach((rule, numbers) ->
        lines.add(
            "%s;%d;%s"
                .formatted(
                    rule,
                    numbers.size(),
                    numbers.stream().map(String::valueOf).collect(Collectors.joining(" ")))));
    Files.write(file, lines);
  }
}
