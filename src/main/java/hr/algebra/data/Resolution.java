package hr.algebra.data;

import java.time.LocalDate;
import java.util.Optional;

public record Resolution(Optional<LocalDate> date, String url) {}
