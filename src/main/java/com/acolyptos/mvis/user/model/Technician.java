package com.acolyptos.mvis.user.model;

import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;

public final class Technician extends User {
  private String authorizationId;
  private LocalDate expirationDate;

  // TODO: For future hook, implement the fingerprint as technicians's
  // authentication process
  // private String fingerprintHash;

  protected Technician() {
    super();
  }

  public Technician(
      String username,
      String passwordHash, String firstName,
      String lastName, String phoneNumber,
      String authorizationId, LocalDate expirationDate) {
    super(username, passwordHash, firstName, lastName, phoneNumber);
    this.authorizationId = Objects.requireNonNull(authorizationId);
    this.expirationDate = Objects.requireNonNull(expirationDate);
  }

  public Technician(
      Long id, String username,
      String passwordHash, String firstName,
      String lastName, String phoneNumber,
      Instant createdAt, Instant updatedAt,
      String authorizationId, LocalDate expirationDate) {
    super(id, username, passwordHash, firstName, lastName, phoneNumber, createdAt, updatedAt);
    this.authorizationId = Objects.requireNonNull(authorizationId);
    this.expirationDate = Objects.requireNonNull(expirationDate);
  }

  @Override
  public UserRole role() {
    return UserRole.TECHNICIAN;
  }

  public String getAuthorizationId() {
    return authorizationId;
  }

  public LocalDate getExpirationDate() {
    return expirationDate;
  }

  public void renewAuthorization(LocalDate expirationDate) {
    this.expirationDate = Objects.requireNonNull(expirationDate);
  }

}
