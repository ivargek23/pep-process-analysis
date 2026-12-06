package hr.algebra.data;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * One PEP, built from its header.
 *
 * @param number PEP number
 * @param title PEP title
 * @param authors author names without email addresses
 * @param status PEP status
 * @param type PEP type
 * @param created creation date, empty if missing or malformed
 * @param resolution decision link and date, empty if the header is missing
 * @param pythonVersion target Python version, if any
 * @param pepDelegate the PEP-Delegate, if any
 * @param sponsor the sponsor, if any
 */
public record Pep(
    int number,
    String title,
    List<String> authors,
    Status status,
    Type type,
    Optional<LocalDate> created,
    Optional<Resolution> resolution,
    Optional<String> pythonVersion,
    Optional<String> pepDelegate,
    Optional<String> sponsor) {}
