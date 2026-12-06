package hr.algebra.data;

import java.util.Map;

/** Known spelling variants of author names, mapped to the spelling used in the analysis. */
public final class AuthorNames {
  public static final Map<String, String> ALIASES =
      Map.of(
          "Seth Michael Larson", "Seth Larson",
          "Marc-Andre Lemburg", "Marc-André Lemburg");

  private AuthorNames() {}
}
