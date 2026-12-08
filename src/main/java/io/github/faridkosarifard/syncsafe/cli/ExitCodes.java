package io.github.faridkosarifard.syncsafe.cli;

import io.github.faridkosarifard.syncsafe.model.Verdict;

/**
 * Process exit codes used by the Syncsafe CLI.
 *
 * <ul>
 *   <li>0 — the live sets are aligned
 *   <li>2 — usage or argument error (Picocli default)
 *   <li>3 — divergences were found
 *   <li>4 — a side could not be read completely
 * </ul>
 */
public final class ExitCodes {
  /** Both live sets were read completely and contain the same keys with the same multiplicities. */
  public static final int ALIGNED = 0;

  /** The command line was invalid, for example an unknown option or an unsupported table format. */
  public static final int USAGE = 2;

  /** Both live sets were read completely, but at least one key differs between them. */
  public static final int DIVERGED = 3;

  /** At least one side could not be read completely, so no comparison was made. */
  public static final int INCOMPLETE = 4;

  private ExitCodes() {}

  /**
   * Maps a verdict to the exit code the CLI returns for it.
   *
   * @param verdict outcome of a verification
   * @return {@link #ALIGNED}, {@link #DIVERGED} or {@link #INCOMPLETE}
   */
  public static int of(Verdict verdict) {
    return switch (verdict) {
      case ALIGNED -> ALIGNED;
      case DIVERGED -> DIVERGED;
      case INCOMPLETE -> INCOMPLETE;
    };
  }
}
