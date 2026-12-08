package io.github.faridkosarifard.syncsafe;

/** Released version of the Syncsafe CLI and report format producer. */
public final class SyncsafeVersion {
  /**
   * Version string of this release, reported by {@code syncsafe --version} and written to the
   * {@code tool_version} field of JSON reports.
   */
  public static final String VERSION = "0.1.1";

  private SyncsafeVersion() {}
}
