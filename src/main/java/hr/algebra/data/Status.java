package hr.algebra.data;

import java.util.Arrays;
import java.util.Optional;

/** The nine PEP statuses defined in PEP 1. */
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

  /**
   * Parses a status header value, ignoring case.
   *
   * @param rawText value of the Status header, may be null
   * @return the status, or empty if it is not one of the nine
   */
  public static Optional<Status> fromString(String rawText) {
    if (rawText == null) {
      return Optional.empty();
    }

    return Arrays.stream(Status.values())
        .filter(status -> status.name().equalsIgnoreCase(rawText.strip()))
        .findFirst();
  }
}
