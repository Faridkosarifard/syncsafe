package io.github.faridkosarifard.syncsafe.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/** Metadata and counts for one side of a verification. */
public final class SideSummary {
  private final TableFormat format;
  private final String location;
  private final Long snapshotId;
  private final Long version;
  private final List<String> keyColumns;
  private final long liveRowCount;
  private final long physicalRowCount;
  private final long deletedRowCount;
  private final String error;

  /**
   * Creates a side summary. The key-column list is copied.
   *
   * @param format table format of this side
   * @param location table location
   * @param snapshotId Iceberg snapshot id that was read, or {@code null}
   * @param version Delta version that was read, or {@code null}
   * @param keyColumns key columns used for the comparison
   * @param liveRowCount number of rows that remain after deletes are applied
   * @param physicalRowCount number of rows stored in the data files, before deletes
   * @param deletedRowCount number of physical rows removed by delete files or deletion vectors
   * @param error error that prevented this side from being read completely, or {@code null}
   */
  public SideSummary(
      TableFormat format,
      String location,
      Long snapshotId,
      Long version,
      List<String> keyColumns,
      long liveRowCount,
      long physicalRowCount,
      long deletedRowCount,
      String error) {
    this.format = Objects.requireNonNull(format, "format");
    this.location = Objects.requireNonNull(location, "location");
    this.snapshotId = snapshotId;
    this.version = version;
    this.keyColumns = Collections.unmodifiableList(new ArrayList<>(keyColumns));
    this.liveRowCount = liveRowCount;
    this.physicalRowCount = physicalRowCount;
    this.deletedRowCount = deletedRowCount;
    this.error = error;
  }

  /**
   * Table format of this side.
   *
   * @return the table format of this side
   */
  public TableFormat format() {
    return format;
  }

  /**
   * Table location of this side.
   *
   * @return the table location of this side
   */
  public String location() {
    return location;
  }

  /**
   * Iceberg snapshot id that was read; empty for Delta sides.
   *
   * @return the Iceberg snapshot id that was read, or empty for a Delta side
   */
  public Optional<Long> snapshotId() {
    return Optional.ofNullable(snapshotId);
  }

  /**
   * Delta version that was read; empty for Iceberg sides.
   *
   * @return the Delta version that was read, or empty for an Iceberg side
   */
  public Optional<Long> version() {
    return Optional.ofNullable(version);
  }

  /**
   * Unmodifiable list of the key columns used for the comparison.
   *
   * @return an unmodifiable list of the key columns used for the comparison
   */
  public List<String> keyColumns() {
    return keyColumns;
  }

  /**
   * Number of rows that remain after delete files or deletion vectors are applied.
   *
   * @return the number of rows that remain after deletes are applied
   */
  public long liveRowCount() {
    return liveRowCount;
  }

  /**
   * Number of rows stored in the data files, before deletes are applied.
   *
   * @return the number of rows stored in the data files, before deletes
   */
  public long physicalRowCount() {
    return physicalRowCount;
  }

  /**
   * Number of physical rows removed by delete files or deletion vectors.
   *
   * @return the number of physical rows removed by delete files or deletion vectors
   */
  public long deletedRowCount() {
    return deletedRowCount;
  }

  /**
   * Error that prevented this side from being read completely; empty if the read succeeded.
   *
   * @return the read error, or empty if this side was read completely
   */
  public Optional<String> error() {
    return Optional.ofNullable(error);
  }

  /**
   * Whether this side could not be read completely, that is, whether it carries an error.
   *
   * @return {@code true} if this side carries a read error
   */
  public boolean incomplete() {
    return error != null;
  }
}
