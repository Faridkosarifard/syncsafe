package io.github.faridkosarifard.syncsafe.fixtures;

/** One row of the fixture customer table used by tests and {@code syncsafe demo}. */
public final class CustomerRow {
  private final long id;
  private final String name;
  private final String city;

  /**
   * Creates a customer row.
   *
   * @param id customer id, the key column of the fixture tables
   * @param name customer name
   * @param city customer city
   */
  public CustomerRow(long id, String name, String city) {
    this.id = id;
    this.name = name;
    this.city = city;
  }

  /**
   * Customer id, the key column of the fixture tables.
   *
   * @return the customer id
   */
  public long id() {
    return id;
  }

  /**
   * Customer name.
   *
   * @return the customer name
   */
  public String name() {
    return name;
  }

  /**
   * Customer city.
   *
   * @return the customer city
   */
  public String city() {
    return city;
  }
}
