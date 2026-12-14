package com.acolyptos.mvis.user.model;

import java.time.Instant;

public final class Cashier extends User {

  protected Cashier() {
    super();
  }

  public Cashier(
      String username,
      String passwordHash, String firstName,
      String lastName, String phoneNumber) {
    super(username, passwordHash, firstName, lastName, phoneNumber);
  }

  public Cashier(
      Long id, String username,
      String passwordHash, String firstName,
      String lastName, String phoneNumber,
      Instant createdAt, Instant updatedAt) {
    super(id, username, passwordHash, firstName, lastName, phoneNumber, createdAt, updatedAt);
  }

  @Override
  public UserRole role() {
    return UserRole.CASHIER;
  }
}
