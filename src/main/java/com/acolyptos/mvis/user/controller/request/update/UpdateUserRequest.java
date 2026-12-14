package com.acolyptos.mvis.user.controller.request.update;

import com.acolyptos.mvis.user.model.UserRole;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "role")
@JsonSubTypes({
    @JsonSubTypes.Type(value = UpdateAdminRequest.class, name = UserRole.ADMIN_VALUE),
    @JsonSubTypes.Type(value = UpdateTechnicianRequest.class, name = UserRole.TECHNICIAN_VALUE),
    @JsonSubTypes.Type(value = UpdateEncoderRequest.class, name = UserRole.ENCODER_VALUE),
    @JsonSubTypes.Type(value = UpdateCashierRequest.class, name = UserRole.CASHIER_VALUE) })
public sealed interface UpdateUserRequest
    permits UpdateAdminRequest, UpdateEncoderRequest, UpdateCashierRequest, UpdateTechnicianRequest {
  String username();

  String password();

  String firstName();

  String lastName();

  String phoneNumber();

  default UserRole role() {
    return switch (this) {
      case UpdateAdminRequest updateAdminRequest -> UserRole.ADMIN;
      case UpdateEncoderRequest updateEncoderRequest -> UserRole.ENCODER;
      case UpdateCashierRequest updateCashierRequest -> UserRole.CASHIER;
      case UpdateTechnicianRequest updateTechnicianRequest -> UserRole.TECHNICIAN;
    };
  }
}
