package io.github.faridkosarifard.syncsafe.model;

import io.github.faridkosarifard.syncsafe.SyncsafeVersion;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Machine-readable result of comparing two live row sets. Schema version 1.0. */
public final class VerificationReport {
  /** Version of the JSON report schema written by this release. */
  public static final String SCHEMA_VERSION = "1.0";

  private final String schemaVersion;
  private final String tool;
  private final String toolVersion;
  private final Instant generatedAt;
  private final List<String> keyColumns;
  private final SideSummary source;
  private final SideSummary target;
  private final Verdict verdict;
  private final long resurrectedCount;
  private final long missingCount;
  private final long countMismatchCount;
  private final List<Divergence> divergences;
  private final int sampleLimit;
  private final String hint;

  /**
   * Creates a report. The key-column and divergence lists are copied. The schema version, tool name
   * ({@code syncsafe}) and tool version are filled in automatically.
   *
   * @param generatedAt time the report was generated
   * @param keyColumns key columns used for the comparison
   * @param source summary of the source side
   * @param target summary of the target side
   * @param verdict overall result of the comparison
   * @param resurrectedCount number of keys that are live on the target but not on the source
   * @param missingCount number of keys that are live on the source but not on the target
   * @param countMismatchCount number of keys that are live on both sides with different
   *     multiplicities
   * @param divergences sampled diverging keys, at most {@code sampleLimit} of them
   * @param sampleLimit maximum number of divergences kept as samples
   * @param hint explanation or troubleshooting hint, or {@code null} if there is none
   */
  public VerificationReport(
      Instant generatedAt,
      List<String> keyColumns,
      SideSummary source,
      SideSummary target,
      Verdict verdict,
      long resurrectedCount,
      long missingCount,
      long countMismatchCount,
      List<Divergence> divergences,
      int sampleLimit,
      String hint) {
    this.schemaVersion = SCHEMA_VERSION;
    this.tool = "syncsafe";
    this.toolVersion = SyncsafeVersion.VERSION;
    this.generatedAt = Objects.requireNonNull(generatedAt, "generatedAt");
    this.keyColumns = Collections.unmodifiableList(new ArrayList<>(keyColumns));
    this.source = Objects.requireNonNull(source, "source");
    this.target = Objects.requireNonNull(target, "target");
    this.verdict = Objects.requireNonNull(verdict, "verdict");
    this.resurrectedCount = resurrectedCount;
    this.missingCount = missingCount;
    this.countMismatchCount = countMismatchCount;
    this.divergences = Collections.unmodifiableList(new ArrayList<>(divergences));
    this.sampleLimit = sampleLimit;
    this.hint = hint;
  }

  /**
   * Version of the JSON report schema, {@value #SCHEMA_VERSION}.
   *
   * @return the schema version
   */
  public String schemaVersion() {
    return schemaVersion;
  }

  /**
   * Name of the tool that produced the report, {@code syncsafe}.
   *
   * @return the tool name
   */
  public String tool() {
    return tool;
  }

  /**
   * Version of Syncsafe that produced the report.
   *
   * @return the tool version
   */
  public String toolVersion() {
    return toolVersion;
  }

  /**
   * Time the report was generated.
   *
   * @return the generation time
   */
  public Instant generatedAt() {
    return generatedAt;
  }

  /**
   * Unmodifiable list of the key columns used for the comparison.
   *
   * @return the key columns
   */
  public List<String> keyColumns() {
    return keyColumns;
  }

  /**
   * Summary of the source side.
   *
   * @return the source summary
   */
  public SideSummary source() {
    return source;
  }

  /**
   * Summary of the target side.
   *
   * @return the target summary
   */
  public SideSummary target() {
    return target;
  }

  /**
   * Overall result of the comparison.
   *
   * @return the verdict
   */
  public Verdict verdict() {
    return verdict;
  }

  /**
   * Number of keys that are live on the target but not on the source.
   *
   * @return the resurrected key count
   */
  public long resurrectedCount() {
    return resurrectedCount;
  }

  /**
   * Number of keys that are live on the source but not on the target.
   *
   * @return the missing key count
   */
  public long missingCount() {
    return missingCount;
  }

  /**
   * Number of keys that are live on both sides with different multiplicities.
   *
   * @return the count-mismatch key count
   */
  public long countMismatchCount() {
    return countMismatchCount;
  }

  /**
   * Total number of diverging keys: resurrected, missing and count-mismatched combined.
   *
   * @return the total number of diverging keys
   */
  public long totalDivergences() {
    return resurrectedCount + missingCount + countMismatchCount;
  }

  /**
   * Unmodifiable list of the sampled diverging keys, at most {@link #sampleLimit()} of them.
   *
   * @return the sampled divergences
   */
  public List<Divergence> divergences() {
    return divergences;
  }

  /**
   * Maximum number of divergences kept as samples in this report.
   *
   * @return the sample limit
   */
  public int sampleLimit() {
    return sampleLimit;
  }

  /**
   * Explanation or troubleshooting hint, for example about missing delete files on the target.
   *
   * @return the hint, or empty if there is none
   */
  public Optional<String> hint() {
    return Optional.ofNullable(hint);
  }

  /**
   * Divergence counts keyed by kind label ({@code resurrected}, {@code missing}, {@code
   * count_mismatch}), in that order.
   *
   * @return a new map of divergence counts by kind label
   */
  public Map<String, Long> summaryCounts() {
    Map<String, Long> counts = new LinkedHashMap<>();
    counts.put(DivergenceKind.RESURRECTED.label(), resurrectedCount);
    counts.put(DivergenceKind.MISSING.label(), missingCount);
    counts.put(DivergenceKind.COUNT_MISMATCH.label(), countMismatchCount);
    return counts;
  }
}
