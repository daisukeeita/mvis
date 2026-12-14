package com.acolyptos.mvis.user.controller.request.create;

import com.acolyptos.mvis.user.model.UserRole;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "role")
@JsonSubTypes({
    @JsonSubTypes.Type(value = CreateAdminRequest.class, name = UserRole.ADMIN_VALUE),
    @JsonSubTypes.Type(value = CreateTechnicianRequest.class, name = UserRole.TECHNICIAN_VALUE),
    @JsonSubTypes.Type(value = CreateEncoderRequest.class, name = UserRole.ENCODER_VALUE),
    @JsonSubTypes.Type(value = CreateCashierRequest.class, name = UserRole.CASHIER_VALUE) })
public sealed interface CreateUserRequest
    permits CreateTechnicianRequest, CreateAdminRequest, CreateCashierRequest, CreateEncoderRequest {
  String username();

  String password();

  String firstName();

  String lastName();

  String phoneNumber();
}
