package com.acolyptos.mvis.user.model;

import java.time.Instant;
import java.util.Objects;

public abstract sealed class User
    permits Admin, Technician, Cashier, Encoder {

  private Long id;
  private String username;
  private String passwordHash;
  private String firstName;
  private String lastName;
  private String phoneNumber;
  private boolean isActive = true;
  private Instant createdAt;
  private Instant updatedAt;

  protected User() {
  }

  protected User(
      String username,
      String passwordHash, String firstName,
      String lastName, String phoneNumber) {
    this.username = Objects.requireNonNull(username);
    this.passwordHash = Objects.requireNonNull(passwordHash);
    this.firstName = Objects.requireNonNull(firstName);
    this.lastName = Objects.requireNonNull(lastName);
    this.phoneNumber = Objects.requireNonNull(phoneNumber);
  }

  protected User(
      Long id, String username,
      String passwordHash, String firstName,
      String lastName, String phoneNumber,
      Instant createdAt, Instant updatedAt) {
    this.id = Objects.requireNonNull(id);
    this.username = Objects.requireNonNull(username);
    this.passwordHash = Objects.requireNonNull(passwordHash);
    this.firstName = Objects.requireNonNull(firstName);
    this.lastName = Objects.requireNonNull(lastName);
    this.phoneNumber = Objects.requireNonNull(phoneNumber);
    this.createdAt = Objects.requireNonNull(createdAt);
    this.updatedAt = Objects.requireNonNull(updatedAt);
  }

  public abstract UserRole role();

  public void changeUsername(String username) {
    this.username = Objects.requireNonNull(username);
  }

  public void changePasswordHash(String passwordHash) {
    this.passwordHash = Objects.requireNonNull(passwordHash);
  }

  public void changeFirstName(String firstName) {
    this.firstName = Objects.requireNonNull(firstName);
  }

  public void changeLastName(String lastName) {
    this.lastName = Objects.requireNonNull(lastName);
  }

  public void changePhoneNumber(String phoneNumber) {
    this.phoneNumber = Objects.requireNonNull(phoneNumber);
  }

  public void deactivate() {
    this.isActive = false;
  }

  public void activate() {
    this.isActive = true;
  }

  public Long getId() {
    return id;
  }

  public String getUsername() {
    return username;
  }

  public String getPasswordHash() {
    return passwordHash;
  }

  public String getFirstName() {
    return firstName;
  }

  public String getLastName() {
    return lastName;
  }

  public String getPhoneNumber() {
    return phoneNumber;
  }

  public boolean isActive() {
    return isActive;
  }

  public Instant getCreatedAt() {
    return createdAt;
  }

  public Instant getUpdatedAt() {
    return updatedAt;
  }

  @Override
  public boolean equals(Object object) {
    if (this == object)
      return true;

    if (!(object instanceof User other))
      return false;

    return getId() != null && getId().equals(other.getId());
  }

  @Override
  public int hashCode() {
    return User.class.hashCode();
  }

}
