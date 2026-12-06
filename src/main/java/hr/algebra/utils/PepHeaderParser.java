package hr.algebra.utils;

import hr.algebra.data.CleaningLog;
import hr.algebra.data.Pep;
import hr.algebra.data.Status;
import hr.algebra.data.Type;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

import static hr.algebra.utils.FieldParsers.parseDate;

public class PepHeaderParser {
  private PepHeaderParser() {}

  private static final String DELIMITER = ":";
  private static final Integer NUMBER_OF_ELEMENTS = 2;


  public static Map<String, String> parse(String text) {
    return Arrays
      .stream(header(text).split("\n(?=\\S)"))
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
