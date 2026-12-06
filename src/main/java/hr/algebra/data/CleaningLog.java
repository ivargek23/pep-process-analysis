package hr.algebra.data;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;

public final class CleaningLog {
  private final Map<String, List<Integer>> rules = new LinkedHashMap<>();

  public void recordLog
    (String rule, int pepNumber) {
    rules.computeIfAbsent(rule, r -> new ArrayList<>()).add(pepNumber);
  }

  public Map<String, List<Integer>> rules() {
    return Collections.unmodifiableMap(rules);
  }

  public void writeCsv(Path file) throws IOException {
    Files.createDirectories(file.getParent());
    List<String> lines = new ArrayList<>();
    lines.add("rule;count;peps");
    rules.forEach((rule, numbers) ->
      lines.add("%s;%d;%s".formatted(rule, numbers.size(),
        numbers.stream().map(String::valueOf).collect(Collectors.joining(" ")))));
    Files.write(file, lines);
  }
}
