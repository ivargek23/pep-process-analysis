package hr.algebra.data;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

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
  Optional<String> sponsor) {
}
