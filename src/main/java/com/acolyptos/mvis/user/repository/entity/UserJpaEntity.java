package com.acolyptos.mvis.user.repository.entity;

import java.time.Instant;
import java.util.Objects;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.acolyptos.mvis.user.model.UserRole;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorType;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;

@Entity
@Table(schema = "iam", name = "users")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "role", discriminatorType = DiscriminatorType.STRING)
@EntityListeners(AuditingEntityListener.class)
public abstract class UserJpaEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "username", length = 100, unique = true, nullable = false)
  private String username;

  @Column(name = "password_hash", length = 255, nullable = false)
  private String passwordHash;

  @Column(name = "first_name", length = 100, nullable = false)
  private String firstName;

  @Column(name = "last_name", length = 100, nullable = false)
  private String lastName;

  @Column(name = "phone_number", length = 20, unique = true, nullable = false)
  private String phoneNumber;

  @Column(name = "is_active", nullable = false)
  private Boolean isActive = true;

  @CreatedDate
  @Column(name = "created_at", unique = false, nullable = false, updatable = false)
  private Instant createdAt;

  @LastModifiedDate
  @Column(name = "updated_at", unique = false, nullable = false, updatable = true)
  private Instant updatedAt;

  protected UserJpaEntity() {}

  protected UserJpaEntity(
      String username,
      String passwordHash,
      String firstName,
      String lastName,
      String phoneNumber,
      Boolean isActive) {
    this.username = Objects.requireNonNull(username);
    this.passwordHash = Objects.requireNonNull(passwordHash);
    this.firstName = Objects.requireNonNull(firstName);
    this.lastName = Objects.requireNonNull(lastName);
    this.phoneNumber = Objects.requireNonNull(phoneNumber);
    this.isActive = Objects.requireNonNull(isActive);
  }

  public abstract UserRole role();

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

  @Override
  public boolean equals(Object object) {
    if (this == object) return true;

    if (!(object instanceof UserJpaEntity other)) return false;

    return getId() != null && getId().equals(other.getId());
  }

  @Override
  public int hashCode() {
    return UserJpaEntity.class.hashCode();
  }
}
