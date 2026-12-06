package hr.algebra.data;

import java.util.Arrays;
import java.util.Optional;

/** The three PEP types defined in PEP 1. */
public enum Type {
  STANDARDS_TRACK,
  INFORMATIONAL,
  PROCESS;

  /**
   * Parses a type header value, ignoring case.
   *
   * @param rawText value of the Type header, may be null
   * @return the type, or empty if it is not one of the three
   */
  public static Optional<Type> fromString(String rawText) {
    if (rawText == null) {
      return Optional.empty();
    }

    return Arrays.stream(Type.values())
        .filter(type -> type.name().equalsIgnoreCase(rawText.strip().replace(' ', '_')))
        .findFirst();
  }
}
