package hr.algebra.utils;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

/** Parser of the header parts. */
public class PepHeaderParser {
  private PepHeaderParser() {}

  private static final String DELIMITER = ":";
  private static final Integer NUMBER_OF_ELEMENTS = 2;

  /**
   * Splits a PEP header into raw field name to value pairs.
   *
   * @param text full content of a PEP file
   * @return header fields in file order, continuation lines joined
   */
  public static Map<String, String> parse(String text) {
    return Arrays.stream(header(text).split("\n(?=\\S)"))
        .map(field -> field.split(DELIMITER, NUMBER_OF_ELEMENTS))
        .filter(parts -> parts.length == NUMBER_OF_ELEMENTS)
        .collect(
            Collectors.toMap(
                parts -> parts[0].strip(),
                parts -> parts[1].strip().replaceAll("\\s+", " "),
                (first, second) -> first,
                LinkedHashMap::new));
  }

  private static String header(String text) {
    return text.split("\n\\s*\n", NUMBER_OF_ELEMENTS)[0];
  }
}
