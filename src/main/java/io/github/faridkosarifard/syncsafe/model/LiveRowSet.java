package io.github.faridkosarifard.syncsafe.model;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** The live (post-delete) key multiset of one table snapshot or version. */
public final class LiveRowSet {
  private final SideSummary summary;
  private final Map<RowKey, Long> counts;

  /**
   * Creates a live row set. The counts map is copied, so later changes to the given map are not
   * visible here.
   *
   * @param summary metadata and counts of the side
   * @param counts number of live rows per key
   */
  public LiveRowSet(SideSummary summary, Map<RowKey, Long> counts) {
    this.summary = Objects.requireNonNull(summary, "summary");
    this.counts = Collections.unmodifiableMap(new LinkedHashMap<>(counts));
  }

  /**
   * Creates a live row set for a side that could not be read completely, with no key counts.
   *
   * @param summary summary of the side, normally carrying the read error
   * @return a live row set with an empty counts map
   */
  public static LiveRowSet incomplete(SideSummary summary) {
    return new LiveRowSet(summary, Map.of());
  }

  /**
   * Metadata and counts of this side.
   *
   * @return the metadata and counts of this side
   */
  public SideSummary summary() {
    return summary;
  }

  /**
   * Unmodifiable map from each live key to the number of live rows with that key.
   *
   * @return an unmodifiable map from each live key to its live row count
   */
  public Map<RowKey, Long> counts() {
    return counts;
  }

  /**
   * Number of live rows with the given key.
   *
   * @param key key to look up
   * @return the live row count for {@code key}, or 0 if the key is not live on this side
   */
  public long countOf(RowKey key) {
    return counts.getOrDefault(key, 0L);
  }

  /**
   * Error that prevented this side from being read completely, if any.
   *
   * @return the read error, or empty if this side was read completely
   */
  public Optional<String> error() {
    return summary.error();
  }

  /**
   * Whether this side could not be read completely, that is, whether it carries an error.
   *
   * @return {@code true} if this side carries a read error
   */
  public boolean incomplete() {
    return summary.incomplete();
  }

  /**
   * Key columns used to build the row keys of this side.
   *
   * @return the key columns used to build the row keys
   */
  public List<String> keyColumns() {
    return summary.keyColumns();
  }
}
