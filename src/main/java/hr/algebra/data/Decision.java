package hr.algebra.data;

import java.time.Instant;

/**
 * One decided or withdrawn Standards Track PEP.
 *
 * @param pep PEP number
 * @param outcome accepted, rejected or withdrawn
 * @param decidedOn commit time of the deciding status change
 * @param days days from the first commit to the deciding status change
 */
public record Decision(int pep, String outcome, Instant decidedOn, long days) {}
