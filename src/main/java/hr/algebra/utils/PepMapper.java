package hr.algebra.utils;

import static hr.algebra.utils.FieldParsers.parseDate;

import hr.algebra.data.AuthorNames;
import hr.algebra.data.CleaningLog;
import hr.algebra.data.Pep;
import hr.algebra.data.Resolution;
import hr.algebra.data.Status;
import hr.algebra.data.Type;
import java.time.LocalDate;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/** Builds {@link Pep} records from raw header fields and records every cleaning decision. */
public final class PepMapper {

  private static final Set<Status> DECIDED =
      EnumSet.of(
          Status.ACCEPTED, Status.PROVISIONAL, Status.FINAL, Status.REJECTED, Status.SUPERSEDED);

  private PepMapper() {}

  /**
   * Converts raw header fields into a {@link Pep}.
   *
   * @param fields raw header fields of one PEP
   * @param log collects every cleaning decision made on the way
   * @return the record, or empty if the PEP is excluded
   */
  public static Optional<Pep> toPep(Map<String, String> fields, CleaningLog log) {
    int number = Integer.parseInt(fields.get("PEP"));

    Optional<Status> status = Status.fromString(fields.get("Status"));
    if (status.isEmpty()) {
      log.recordLog("Status not among the 9 allowed statuses: excluded", number);
      return Optional.empty();
    }

    Optional<Type> type = Type.fromString(fields.get("Type"));
    if (type.isEmpty()) {
      log.recordLog("Type not among the 3 allowed types: excluded", number);
      return Optional.empty();
    }

    String rawCreated = fields.get("Created");
    Optional<LocalDate> created = parseDate(rawCreated);
    if (created.isEmpty()) {
      log.recordLog(
          rawCreated == null ? "Created header missing" : "Created not in dd-mmm-yyyy format",
          number);
    }

    String rawResolution = fields.get("Resolution");
    Optional<Resolution> resolution = FieldParsers.parseResolution(rawResolution);
    if (type.get() == Type.STANDARDS_TRACK) {
      logResolution(rawResolution, resolution, status.get(), number, log);
    }

    List<String> authors =
        FieldParsers.authors(fields.get("Author")).stream()
            .map(name -> {
              String canonical = AuthorNames.ALIASES.getOrDefault(name, name);
              if (!canonical.equals(name)) {
                log.recordLog("Author name variant merged: " + name + " -> " + canonical, number);
              }
              return canonical;
            })
            .distinct()
            .toList();
    if (authors.isEmpty()) {
      log.recordLog("Author header missing or empty", number);
    }

    return Optional.of(
        new Pep(
            number,
            fields.get("Title"),
            authors,
            status.get(),
            type.get(),
            created,
            resolution,
            Optional.empty(),
            Optional.empty(),
            Optional.empty()));
  }

  private static void logResolution(
      String raw, Optional<Resolution> resolution, Status status, int number, CleaningLog log) {
    if (raw == null) {
      log.recordLog(
          DECIDED.contains(status)
              ? "Decided Standards Track PEP without Resolution header"
              : "Undecided Standards Track PEP without Resolution header (expected)",
          number);
    } else if (resolution.isEmpty()) {
      log.recordLog("Resolution header in an unrecognised format", number);
    } else if (resolution.get().date().isEmpty()) {
      log.recordLog("Resolution is a link without a date", number);
    }
  }
}
