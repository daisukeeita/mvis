package com.acolyptos.mvis.user.repository.entity;

import java.time.LocalDate;
import java.util.Objects;

import com.acolyptos.mvis.user.model.UserRole;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(schema = "iam", name = "technicians")
@PrimaryKeyJoinColumn(name = "user_id")
@DiscriminatorValue(UserRole.TECHNICIAN_VALUE)
public final class TechnicianJpaEntity extends UserJpaEntity {

  // TODO: For future hook, implement the fingerprint as technicians's
  // authentication process
  // @Column(name "fingerprint_hash", nullable = false)
  // private String fingerprintHash;

  @Column(name = "authorization_id", length = 100, unique = true, nullable = false)
  private String authorizationId;

  @Column(name = "expiration_date", nullable = false)
  private LocalDate expirationDate;

  protected TechnicianJpaEntity() {
    super();
  }

  public TechnicianJpaEntity(
      String username, String passwordHash,
      String firstName, String lastName,
      String phoneNumber, Boolean isActive,
      String authorizationId, LocalDate expirationDate) {
    super(username, passwordHash, firstName, lastName, phoneNumber, isActive);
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
