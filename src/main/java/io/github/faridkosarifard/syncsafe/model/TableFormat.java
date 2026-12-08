package io.github.faridkosarifard.syncsafe.model;

/** Lakehouse table formats Syncsafe can read in this release. */
public enum TableFormat {
  /** Apache Iceberg. */
  ICEBERG,
  /** Delta Lake. */
  DELTA;

  /**
   * Parses a format name, ignoring surrounding whitespace and case. Accepts {@code iceberg} and
   * {@code apache-iceberg} for Iceberg, and {@code delta}, {@code delta-lake} and {@code deltalake}
   * for Delta.
   *
   * @param raw format name to parse
   * @return the matching format
   * @throws IllegalArgumentException if {@code raw} is {@code null} or not a supported format name
   */
  public static TableFormat fromString(String raw) {
    if (raw == null) {
      throw new IllegalArgumentException("table format must not be null");
    }
    String normalized = raw.trim().toLowerCase();
    if ("iceberg".equals(normalized) || "apache-iceberg".equals(normalized)) {
      return ICEBERG;
    }
    if ("delta".equals(normalized)
        || "delta-lake".equals(normalized)
        || "deltalake".equals(normalized)) {
      return DELTA;
    }
    throw new IllegalArgumentException(
        "unsupported table format: " + raw + " (expected iceberg or delta)");
  }

  /**
   * Lowercase name of this format ({@code iceberg} or {@code delta}), as written to reports.
   *
   * @return the lowercase format name
   */
  public String label() {
    return name().toLowerCase();
  }
}
