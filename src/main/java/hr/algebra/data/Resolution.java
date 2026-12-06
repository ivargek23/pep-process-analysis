package hr.algebra.data;

import java.time.LocalDate;
import java.util.Optional;

/**
 * The Resolution header of a PEP: a link to the decision post, optionally with a date.
 *
 * @param date decision date, empty if the header holds only a link
 * @param url link to the decision post
 */
public record Resolution(Optional<LocalDate> date, String url) {}
