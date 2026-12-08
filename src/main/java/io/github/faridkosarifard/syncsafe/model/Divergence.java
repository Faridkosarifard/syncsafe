package io.github.faridkosarifard.syncsafe.model;

import java.util.Objects;

/** One sampled key that differs between the source and target live sets. */
public final class Divergence {
  private final DivergenceKind kind;
  private final RowKey key;
  private final long sourceCount;
  private final long targetCount;

  /**
   * Creates a divergence for one key.
   *
   * @param kind how the key disagrees between the two sides
   * @param key the diverging key
   * @param sourceCount number of live source rows with this key
   * @param targetCount number of live target rows with this key
   */
  public Divergence(DivergenceKind kind, RowKey key, long sourceCount, long targetCount) {
    this.kind = Objects.requireNonNull(kind, "kind");
    this.key = Objects.requireNonNull(key, "key");
    this.sourceCount = sourceCount;
    this.targetCount = targetCount;
  }

  /**
   * How the key disagrees between the two sides.
   *
   * @return how the key disagrees between the two sides
   */
  public DivergenceKind kind() {
    return kind;
  }

  /**
   * The diverging key.
   *
   * @return the diverging key
   */
  public RowKey key() {
    return key;
  }

  /**
   * Number of live source rows with this key.
   *
   * @return the number of live source rows with this key
   */
  public long sourceCount() {
    return sourceCount;
  }

  /**
   * Number of live target rows with this key.
   *
   * @return the number of live target rows with this key
   */
  public long targetCount() {
    return targetCount;
  }
}
