package com.acolyptos.mvis.user.controller.response;

import java.time.LocalDate;
import java.time.OffsetDateTime;

import com.acolyptos.mvis.user.model.UserRole;

public final record TechnicianResponse(
    Long id,
    String username,
    String name,
    String phoneNumber,
    boolean isActive,
    OffsetDateTime createdAt,
    OffsetDateTime updatedAt,
    String authorizationId,
    LocalDate expirationDate) implements UserResponse {

  @Override
  public UserRole role() {
    return UserRole.TECHNICIAN;
  }
}
