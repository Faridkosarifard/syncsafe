package io.github.faridkosarifard.syncsafe.fixtures;

import java.util.List;
import java.util.Set;

/** Shared fixture rows: ten customers, three of which are deleted in the "after DELETE" cases. */
public final class FixtureData {
  /** Key columns of the fixture tables: just {@code id}. */
  public static final List<String> KEYS = List.of("id");

  /** The ten fixture customers with ids 1 to 10, in id order. */
  public static final List<CustomerRow> CUSTOMERS =
      List.of(
          new CustomerRow(1, "Ada", "Berlin"),
          new CustomerRow(2, "Grace", "Hamburg"),
          new CustomerRow(3, "Alan", "Munich"),
          new CustomerRow(4, "Katherine", "Cologne"),
          new CustomerRow(5, "Donald", "Frankfurt"),
          new CustomerRow(6, "Barbara", "Stuttgart"),
          new CustomerRow(7, "Edsger", "Dresden"),
          new CustomerRow(8, "Frances", "Leipzig"),
          new CustomerRow(9, "Linus", "Bremen"),
          new CustomerRow(10, "Radia", "Hannover"));

  /** Ids of the three customers (2, 5 and 9) that are deleted in the "after DELETE" fixtures. */
  public static final Set<Long> DELETED_IDS = Set.of(2L, 5L, 9L);

  private FixtureData() {}

  /**
   * The fixture customers that remain after the delete.
   *
   * @return {@link #CUSTOMERS} without the rows whose id is in {@link #DELETED_IDS}
   */
  public static List<CustomerRow> liveRows() {
    return CUSTOMERS.stream().filter(row -> !DELETED_IDS.contains(row.id())).toList();
  }
}
