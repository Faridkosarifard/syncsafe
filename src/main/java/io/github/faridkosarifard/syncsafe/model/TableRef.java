package io.github.faridkosarifard.syncsafe.model;

import java.nio.file.Path;
import java.util.Objects;
import java.util.Optional;

/**
 * Identifies one side of a verification: a table location, its format, and an optional snapshot
 * (Iceberg) or version (Delta).
 */
public final class TableRef {
  private final TableFormat format;
  private final Path path;
  private final Long snapshotId;
  private final Long version;

  /**
   * Creates a table reference. The path is made absolute and normalized.
   *
   * @param format table format
   * @param path table location on the local file system
   * @param snapshotId Iceberg snapshot id to read, or {@code null} for the current snapshot
   * @param version Delta version to read, or {@code null} for the latest version
   */
  public TableRef(TableFormat format, Path path, Long snapshotId, Long version) {
    this.format = Objects.requireNonNull(format, "format");
    this.path = Objects.requireNonNull(path, "path").toAbsolutePath().normalize();
    this.snapshotId = snapshotId;
    this.version = version;
  }

  /**
   * Parses {@code format:path} specifications such as {@code iceberg:/tmp/orders} or {@code
   * delta:/tmp/orders}.
   *
   * @param spec specification of the form {@code format:path}
   * @return a table reference with no snapshot id or version
   * @throws IllegalArgumentException if {@code spec} is empty, has no {@code format:} prefix, has
   *     no path, or names an unsupported format
   */
  public static TableRef parse(String spec) {
    return parse(spec, null, null);
  }

  /**
   * Parses a {@code format:path} specification and attaches a snapshot id or version. A {@code
   * file:} or {@code file://} prefix on the path is removed.
   *
   * @param spec specification of the form {@code format:path}
   * @param snapshotId Iceberg snapshot id to read, or {@code null} for the current snapshot
   * @param version Delta version to read, or {@code null} for the latest version
   * @return the parsed table reference
   * @throws IllegalArgumentException if {@code spec} is empty, has no {@code format:} prefix, has
   *     no path, or names an unsupported format
   */
  public static TableRef parse(String spec, Long snapshotId, Long version) {
    if (spec == null || spec.isBlank()) {
      throw new IllegalArgumentException("table specification must not be empty");
    }
    int colon = spec.indexOf(':');
    if (colon <= 0) {
      throw new IllegalArgumentException(
          "table specification must be format:path, for example iceberg:/tmp/table: " + spec);
    }
    String formatToken = spec.substring(0, colon);
    String remainder = spec.substring(colon + 1);
    if (remainder.startsWith("file://")) {
      remainder = Path.of(java.net.URI.create(remainder)).toString();
    } else if (remainder.startsWith("file:")) {
      remainder = remainder.substring("file:".length());
    }
    if (remainder.isBlank()) {
      throw new IllegalArgumentException("table path is missing in: " + spec);
    }
    return new TableRef(
        TableFormat.fromString(formatToken), Path.of(remainder), snapshotId, version);
  }

  /**
   * Table format of this side.
   *
   * @return the table format
   */
  public TableFormat format() {
    return format;
  }

  /**
   * Absolute, normalized local path of the table.
   *
   * @return the table path
   */
  public Path path() {
    return path;
  }

  /**
   * Iceberg snapshot id to read; empty if the current snapshot is used.
   *
   * @return the snapshot id, or empty if none was given
   */
  public Optional<Long> snapshotId() {
    return Optional.ofNullable(snapshotId);
  }

  /**
   * Delta version to read; empty if the latest version is used.
   *
   * @return the version, or empty if none was given
   */
  public Optional<Long> version() {
    return Optional.ofNullable(version);
  }

  /**
   * Copies this reference with a different snapshot id.
   *
   * @param id Iceberg snapshot id, or {@code null} to clear it
   * @return a new table reference with the given snapshot id
   */
  public TableRef withSnapshotId(Long id) {
    return new TableRef(format, path, id, version);
  }

  /**
   * Copies this reference with a different version.
   *
   * @param ver Delta version, or {@code null} to clear it
   * @return a new table reference with the given version
   */
  public TableRef withVersion(Long ver) {
    return new TableRef(format, path, snapshotId, ver);
  }

  /**
   * The table path as a {@code file:} URI string, as passed to the format readers.
   *
   * @return the location URI
   */
  public String locationUri() {
    return path.toUri().toString();
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append(format.label()).append(':').append(path);
    snapshotId().ifPresent(id -> sb.append("@snapshot=").append(id));
    version().ifPresent(v -> sb.append("@version=").append(v));
    return sb.toString();
  }
}
