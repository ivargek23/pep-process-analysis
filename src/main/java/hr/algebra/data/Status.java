package hr.algebra.data;

import java.util.Arrays;
import java.util.Optional;

public enum Status {
  DRAFT,
  ACTIVE,
  ACCEPTED,
  PROVISIONAL,
  DEFERRED,
  REJECTED,
  WITHDRAWN,
  FINAL,
  SUPERSEDED;

  public static Optional<Status> fromString(String rawText) {
    if (rawText == null) {
      return Optional.empty();
    }

    return Arrays.stream(Status.values())
      .filter(status -> status.name().equalsIgnoreCase(rawText.strip()))
        .findFirst();
  }
}
