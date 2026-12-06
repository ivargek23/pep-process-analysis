package hr.algebra.data;

import java.util.Arrays;
import java.util.Optional;

public enum Type {
  STANDARDS_TRACK,
  INFORMATIONAL,
  PROCESS;

  public static Optional<Type> fromString(String rawText) {
    if (rawText == null) {
      return Optional.empty();
    }

    return Arrays.stream(Type.values())
      .filter(type -> type.name().equalsIgnoreCase(rawText.strip().replace(' ', '_')))
      .findFirst();
  }
}
