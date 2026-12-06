package hr.algebra.data;

import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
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

  private static final Map<String, Status> ALIASES =
      Map.of(
          "acepted",
          ACCEPTED,
          "draught",
          DRAFT,
          "withdrawal",
          WITHDRAWN,
          "postponed",
          DEFERRED,
          "approved",
          ACCEPTED,
          "finished",
          FINAL,
          "complete",
          FINAL,
          "replaced",
          SUPERSEDED);

  /**
   * Parses a status header value, ignoring case.
   *
   * @param raw value of the Status header, may be null
   * @return the status, or empty if it is not one of the nine
   */
  public static Optional<Status> fromString(String raw) {
    if (raw == null) {
      return Optional.empty();
    }
    String key = raw.strip();
    return Arrays.stream(values())
        .filter(status -> status.name().equalsIgnoreCase(key))
        .findFirst()
        .or(() -> Optional.ofNullable(ALIASES.get(key.toLowerCase(Locale.ROOT))));
  }
}
