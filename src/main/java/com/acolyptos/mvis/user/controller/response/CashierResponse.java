package com.acolyptos.mvis.user.controller.response;

import java.time.OffsetDateTime;

import com.acolyptos.mvis.user.model.UserRole;

public final record CashierResponse(
    Long id,
    String username,
    String name,
    String phoneNumber,
    boolean isActive,
    OffsetDateTime createdAt,
    OffsetDateTime updatedAt) implements UserResponse {

  @Override
  public UserRole role() {
    return UserRole.CASHIER;
  }
}
