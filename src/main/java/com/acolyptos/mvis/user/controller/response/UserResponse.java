package com.acolyptos.mvis.user.controller.response;

import java.time.OffsetDateTime;

import com.acolyptos.mvis.user.model.UserRole;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "role", visible = true)
@JsonSubTypes({
    @JsonSubTypes.Type(value = AdminResponse.class, name = UserRole.ADMIN_VALUE),
    @JsonSubTypes.Type(value = TechnicianResponse.class, name = UserRole.TECHNICIAN_VALUE),
    @JsonSubTypes.Type(value = EncoderResponse.class, name = UserRole.ENCODER_VALUE),
    @JsonSubTypes.Type(value = CashierResponse.class, name = UserRole.CASHIER_VALUE) })
public sealed interface UserResponse
    permits AdminResponse, TechnicianResponse, EncoderResponse, CashierResponse {
  Long id();

  String username();

  String name();

  String phoneNumber();

  boolean isActive();

  @JsonProperty("role")
  UserRole role();

  OffsetDateTime createdAt();

  OffsetDateTime updatedAt();
}
