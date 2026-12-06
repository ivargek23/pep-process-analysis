package hr.algebra.data;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/** Time from the first commit of a PEP to the commit that records its outcome. */
public final class DecisionTimes {

  private DecisionTimes() {}

  /**
   * Computes days to decision for decided and withdrawn Standards Track PEPs.
   *
   * @param peps parsed PEPs
   * @param changes status history from Git
   * @param log records every PEP left out
   * @return days to decision, grouped by outcome
   */
  public static List<Decision> decisions(
      List<Pep> peps, List<PepHistory.StatusChange> changes, CleaningLog log) {
    Map<Integer, List<PepHistory.StatusChange>> byPep =
        changes.stream().collect(Collectors.groupingBy(PepHistory.StatusChange::pep));
    List<Decision> result = new ArrayList<>();

    for (Pep pep : peps) {
      if (pep.type() != Type.STANDARDS_TRACK) {
        continue;
      }
      List<PepHistory.StatusChange> history = byPep.getOrDefault(pep.number(), List.of());
      String outcome = outcomeOf(pep, history);
      if (outcome == null) {
        if (pep.status() == Status.SUPERSEDED) {
          log.recordLog(
              "Superseded Standards Track PEP without a decision in the Git history: no outcome",
              pep.number());
        }
        continue;
      }
      Optional<Instant> decision =
          history.stream()
              .filter(change ->
                  Status.fromString(change.status())
                      .filter(status -> status != Status.SUPERSEDED)
                      .map(DecisionTimes::outcome)
                      .filter(outcome::equals)
                      .isPresent())
              .map(PepHistory.StatusChange::when)
              .findFirst();
      if (decision.isEmpty()) {
        log.recordLog(
            "Standards Track PEP without its outcome in the Git history: no time to decision",
            pep.number());
        continue;
      }
      long days = Duration.between(history.get(0).when(), decision.get()).toDays();
      result.add(new Decision(pep.number(), outcome, decision.get(), days));
    }
    return result;
  }

  private static String outcome(Status status) {
    return switch (status) {
      case ACCEPTED, PROVISIONAL, FINAL -> "accepted";
      case REJECTED -> "rejected";
      case WITHDRAWN -> "withdrawn";
      default -> null;
    };
  }

  /** Outcome of a PEP: "accepted", "rejected", "withdrawn", or null if it has none. */
  public static String outcomeOf(Pep pep, List<PepHistory.StatusChange> history) {
    if (pep.status() != Status.SUPERSEDED) {
      return outcome(pep.status());
    }
    String last = null;
    for (PepHistory.StatusChange change : history) {
      String outcome = Status.fromString(change.status()).map(DecisionTimes::outcome).orElse(null);
      if (outcome != null) {
        last = outcome;
      }
    }
    return last;
  }
}
