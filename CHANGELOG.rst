Changelog
=========

All notable changes to this project are documented here. The format follows
`Keep a Changelog <https://keepachangelog.com/en/1.1.0/>`_ and the project uses
`Semantic Versioning <https://semver.org/>`_. The JSON report has its own
``schema_version``.

Unreleased
----------

0.1.1 - 2026-12-08
------------------

Added
~~~~~

* Publishing to Maven Central from GitHub releases or a manual workflow run:
  sources and javadoc jars, GPG signing and the Central Portal publishing
  plugin. The upload waits in the portal for manual publishing. The shaded
  ``-all`` CLI jar stays a GitHub release asset and is not published to
  Maven Central.

Changed
~~~~~~~

* Javadoc for the public API is complete, so the javadoc jar builds without
  doclint warnings.

Fixed
~~~~~

* Iceberg key columns are resolved against the schema of the chosen
  snapshot. Nested key paths are rejected, and an unresolvable key fails
  instead of being read as null.
* Temporal, binary and UUID key values are canonicalized across formats, so
  identical rows keyed on those types match between Delta and Iceberg.
* Timestamp keys keep nanosecond precision and are floored before 1970.
  Values at the edges of the long microsecond range no longer overflow, and
  non-integer timestamp keys are written as JSON strings.
* Vulnerable transitive dependencies (log4j, snappy-java, commons-lang3)
  are pinned, and Jackson and AssertJ are upgraded.

0.1.0 - 2026-11-22
------------------

Added
~~~~~

* Live-set readers for Apache Iceberg (HadoopTables, format v2 position and
  equality deletes via IcebergGenerics) and Delta Lake (Delta Kernel 4.4, on-disk
  deletion vectors).
* Comparison of live key multisets with ``resurrected``, ``missing`` and
  ``count_mismatch`` divergences, plus a hint when physical counts match but
  live counts do not.
* ``syncsafe verify``, ``report`` and ``demo`` commands. JSON schema 1.0 and a
  human-readable text report. Exit codes 0 (aligned), 3 (diverged) and 4
  (incomplete).
* Local fixture tables that reproduce an aligned conversion and a conversion
  that copied data-file pointers but dropped deletion vectors.
* Unit and end-to-end tests, Spotless/Checkstyle, JaCoCo coverage gates and
  GitHub Actions CI.
