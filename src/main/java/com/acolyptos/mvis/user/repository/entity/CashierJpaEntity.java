package com.acolyptos.mvis.user.repository.entity;

import com.acolyptos.mvis.user.model.UserRole;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(schema = "iam", name = "cashiers")
@PrimaryKeyJoinColumn(name = "user_id")
@DiscriminatorValue(UserRole.CASHIER_VALUE)
public final class CashierJpaEntity extends UserJpaEntity {

  protected CashierJpaEntity() {
    super();
  }

  public CashierJpaEntity(
      String username, String passwordHash,
      String firstName, String lastName,
      String phoneNumber, Boolean isActive) {
    super(username, passwordHash, firstName, lastName, phoneNumber, isActive);
  }

  @Override
  public UserRole role() {
    return UserRole.CASHIER;
  }
}
