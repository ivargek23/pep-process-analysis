package hr.algebra.utils;

import hr.algebra.data.Resolution;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class FieldParsers {
  private FieldParsers() {}

  private static final DateTimeFormatter PEP_DATE =
      DateTimeFormatter.ofPattern("d-MMM-uuuu", Locale.ENGLISH);
  private static final Pattern RESOLUTION =
      Pattern.compile("^`?(?:(\\d{1,2}-[A-Za-z]{3}-\\d{4})\\s*<)?(https?://[^>`\\s]+)");
  private static final Pattern AUTHOR_SEPARATOR =
      Pattern.compile(",\\s*(?!(?:Jr|Sr)\\.?(?:\\s|<|,|$))");
  private static final Pattern EMAIL = Pattern.compile("\\s*<[^>]*>");

  static Optional<LocalDate> parseDate(String raw) {
    if (raw == null || raw.isBlank()) {
      return Optional.empty();
    }
    try {
      return Optional.of(LocalDate.parse(raw.strip(), PEP_DATE));
    } catch (DateTimeParseException _) {
      return Optional.empty();
    }
  }

  static Optional<Resolution> parseResolution(String raw) {
    if (raw == null || raw.isBlank()) {
      return Optional.empty();
    }

    Matcher matcher = RESOLUTION.matcher(raw.strip());
    if (!matcher.find()) {
      return Optional.empty();
    }

    return Optional.of(new Resolution(parseDate(matcher.group(1)), matcher.group(2)));
  }

  static List<String> authors(String raw) {
    if (raw == null) {
      return List.of();
    }
    return AUTHOR_SEPARATOR
        .splitAsStream(raw)
        .map(author -> EMAIL.matcher(author).replaceAll("").strip())
        .filter(author -> !author.isEmpty())
        .toList();
  }
}
