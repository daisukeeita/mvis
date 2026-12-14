package com.acolyptos.mvis.user.repository.entity;

import com.acolyptos.mvis.user.model.UserRole;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(schema = "iam", name = "admins")
@PrimaryKeyJoinColumn(name = "user_id")
@DiscriminatorValue(UserRole.ADMIN_VALUE)
public final class AdminJpaEntity extends UserJpaEntity {

  protected AdminJpaEntity() {
    super();
  }

  public AdminJpaEntity(
      String username, String passwordHash,
      String firstName, String lastName,
      String phoneNumber, Boolean isActive) {
    super(username, passwordHash, firstName, lastName, phoneNumber, isActive);
  }

  @Override
  public UserRole role() {
    return UserRole.ADMIN;
  }
}
