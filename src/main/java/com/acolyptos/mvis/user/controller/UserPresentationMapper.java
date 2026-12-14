package com.acolyptos.mvis.user.controller;

import java.time.OffsetDateTime;

import org.springframework.stereotype.Component;

import com.acolyptos.mvis.user.controller.request.create.CreateAdminRequest;
import com.acolyptos.mvis.user.controller.request.create.CreateCashierRequest;
import com.acolyptos.mvis.user.controller.request.create.CreateEncoderRequest;
import com.acolyptos.mvis.user.controller.request.create.CreateTechnicianRequest;
import com.acolyptos.mvis.user.controller.request.create.CreateUserRequest;
import com.acolyptos.mvis.user.controller.request.update.UpdateTechnicianRequest;
import com.acolyptos.mvis.user.controller.request.update.UpdateUserRequest;
import com.acolyptos.mvis.user.controller.response.AdminResponse;
import com.acolyptos.mvis.user.controller.response.CashierResponse;
import com.acolyptos.mvis.user.controller.response.EncoderResponse;
import com.acolyptos.mvis.user.controller.response.TechnicianResponse;
import com.acolyptos.mvis.user.controller.response.UserResponse;
import com.acolyptos.mvis.user.model.Admin;
import com.acolyptos.mvis.user.model.Cashier;
import com.acolyptos.mvis.user.model.Encoder;
import com.acolyptos.mvis.user.model.Technician;
import com.acolyptos.mvis.user.model.User;

@Component
public final class UserPresentationMapper {

  public User toDomain(CreateUserRequest request) {
    return switch (request) {
      case CreateAdminRequest admin ->
        new Admin(
            admin.username(),
            admin.password(),
            admin.firstName(),
            admin.lastName(),
            admin.phoneNumber());
      case CreateTechnicianRequest technician ->
        new Technician(
            technician.username(),
            technician.password(),
            technician.firstName(),
            technician.lastName(),
            technician.phoneNumber(),
            technician.authorizationId(),
            technician.expirationDate());

      case CreateEncoderRequest encoder ->
        new Encoder(
            encoder.username(),
            encoder.password(),
            encoder.firstName(),
            encoder.lastName(),
            encoder.phoneNumber());

      case CreateCashierRequest cashier ->
        new Cashier(
            cashier.username(),
            cashier.password(),
            cashier.firstName(),
            cashier.lastName(),
            cashier.phoneNumber());

    };
  }

  public UserResponse toResponse(User user, OffsetDateTime createdAt, OffsetDateTime updatedAt) {
    return switch (user) {
      case Admin admin -> new AdminResponse(
          admin.getId(),
          admin.getUsername(),
          admin.getFirstName() + " " + admin.getLastName(),
          admin.getPhoneNumber(),
          admin.isActive(),
          createdAt,
          updatedAt);
      case Encoder encoder -> new EncoderResponse(
          encoder.getId(),
          encoder.getUsername(),
          encoder.getFirstName() + " " + encoder.getLastName(),
          encoder.getPhoneNumber(),
          encoder.isActive(),
          createdAt,
          updatedAt);
      case Cashier cashier -> new CashierResponse(
          cashier.getId(),
          cashier.getUsername(),
          cashier.getFirstName() + " " + cashier.getLastName(),
          cashier.getPhoneNumber(),
          cashier.isActive(),
          createdAt,
          updatedAt);
      case Technician technician -> new TechnicianResponse(
          technician.getId(),
          technician.getUsername(),
          technician.getFirstName() + " " + technician.getLastName(),
          technician.getPhoneNumber(),
          technician.isActive(),
          createdAt,
          updatedAt,
          technician.getAuthorizationId(),
          technician.getExpirationDate());
    };
  }

  public User updateExistingUser(User existingUser, UpdateUserRequest updateRequest) {
    existingUser.changeUsername(updateRequest.username());
    existingUser.changeFirstName(updateRequest.firstName());
    existingUser.changeLastName(updateRequest.lastName());
    existingUser.changePhoneNumber(updateRequest.phoneNumber());

    if (updateRequest instanceof UpdateTechnicianRequest technicianRequest) {
      ((Technician) existingUser).renewAuthorization(
          technicianRequest.expirationDate());
    }

    return existingUser;
  }
}
