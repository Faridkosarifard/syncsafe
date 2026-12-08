package io.github.faridkosarifard.syncsafe.read;

import io.github.faridkosarifard.syncsafe.model.LiveRowSet;
import io.github.faridkosarifard.syncsafe.model.TableRef;
import java.io.IOException;
import java.util.List;

/** Reads the live (post-delete) row set of one table snapshot or version. */
public interface LiveSetReader {
  /**
   * Reads the live row set of the given table snapshot or version, keyed by the given columns.
   *
   * @param table table to read, with an optional snapshot id or version
   * @param keyColumns columns that form the row key
   * @return the live row set of the chosen snapshot or version
   * @throws IOException if the table or its data or delete files cannot be read
   */
  LiveRowSet read(TableRef table, List<String> keyColumns) throws IOException;
}
