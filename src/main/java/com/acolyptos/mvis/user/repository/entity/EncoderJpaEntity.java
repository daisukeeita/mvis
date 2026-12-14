package com.acolyptos.mvis.user.repository.entity;

import com.acolyptos.mvis.user.model.UserRole;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(schema = "iam", name = "encoders")
@PrimaryKeyJoinColumn(name = "user_id")
@DiscriminatorValue(UserRole.ENCODER_VALUE)
public final class EncoderJpaEntity extends UserJpaEntity {

  protected EncoderJpaEntity() {
    super();
  }

  public EncoderJpaEntity(
      String username, String passwordHash,
      String firstName, String lastName,
      String phoneNumber, Boolean isActive) {
    super(username, passwordHash, firstName, lastName, phoneNumber, isActive);
  }

  @Override
  public UserRole role() {
    return UserRole.ENCODER;
  }
}
