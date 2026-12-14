package com.acolyptos.mvis.user.repository;

import org.springframework.stereotype.Component;

import com.acolyptos.mvis.user.model.Admin;
import com.acolyptos.mvis.user.model.Cashier;
import com.acolyptos.mvis.user.model.Encoder;
import com.acolyptos.mvis.user.model.Technician;
import com.acolyptos.mvis.user.model.User;
import com.acolyptos.mvis.user.repository.entity.AdminJpaEntity;
import com.acolyptos.mvis.user.repository.entity.CashierJpaEntity;
import com.acolyptos.mvis.user.repository.entity.EncoderJpaEntity;
import com.acolyptos.mvis.user.repository.entity.TechnicianJpaEntity;
import com.acolyptos.mvis.user.repository.entity.UserJpaEntity;

@Component
public class UserPersistenceMapper {

  public UserJpaEntity toEntity(User user) {
    return switch (user) {
      case Admin admin -> new AdminJpaEntity(
          admin.getUsername(),
          admin.getPasswordHash(),
          admin.getFirstName(),
          admin.getLastName(),
          admin.getPhoneNumber(),
          admin.isActive());
      case Encoder encoder -> new EncoderJpaEntity(
          encoder.getUsername(),
          encoder.getPasswordHash(),
          encoder.getFirstName(),
          encoder.getLastName(),
          encoder.getPhoneNumber(),
          encoder.isActive());
      case Cashier cashier -> new CashierJpaEntity(
          cashier.getUsername(),
          cashier.getPasswordHash(),
          cashier.getFirstName(),
          cashier.getLastName(),
          cashier.getPhoneNumber(),
          cashier.isActive());
      case Technician technician -> new TechnicianJpaEntity(
          technician.getUsername(),
          technician.getPasswordHash(),
          technician.getFirstName(),
          technician.getLastName(),
          technician.getPhoneNumber(),
          technician.isActive(),
          technician.getAuthorizationId(),
          technician.getExpirationDate());
    };
  }

  public UserJpaEntity copyInto(User user, UserJpaEntity userJpaEntity) {
    userJpaEntity.changeUsername(user.getUsername());
    userJpaEntity.changeFirstName(user.getFirstName());
    userJpaEntity.changeLastName(user.getLastName());
    userJpaEntity.changePhoneNumber(user.getPhoneNumber());

    if (userJpaEntity instanceof TechnicianJpaEntity technicianEntity &&
        user instanceof Technician technicianDomain) {
      technicianEntity.renewAuthorization(technicianDomain.getExpirationDate());
    }

    return userJpaEntity;
  }

  public User toDomain(UserJpaEntity userJpaEntity) {
    return switch (userJpaEntity) {
      case AdminJpaEntity adminJpaEntity -> new Admin(
          adminJpaEntity.getId(),
          adminJpaEntity.getUsername(),
          adminJpaEntity.getPasswordHash(),
          adminJpaEntity.getFirstName(),
          adminJpaEntity.getLastName(),
          adminJpaEntity.getPhoneNumber(),
          adminJpaEntity.getCreatedAt(),
          adminJpaEntity.getUpdatedAt());
      case EncoderJpaEntity encoderJpaEntity -> new Encoder(
          encoderJpaEntity.getId(),
          encoderJpaEntity.getUsername(),
          encoderJpaEntity.getPasswordHash(),
          encoderJpaEntity.getFirstName(),
          encoderJpaEntity.getLastName(),
          encoderJpaEntity.getPhoneNumber(),
          encoderJpaEntity.getCreatedAt(),
          encoderJpaEntity.getUpdatedAt());
      case CashierJpaEntity cashierJpaEntity -> new Cashier(
          cashierJpaEntity.getId(),
          cashierJpaEntity.getUsername(),
          cashierJpaEntity.getPasswordHash(),
          cashierJpaEntity.getFirstName(),
          cashierJpaEntity.getLastName(),
          cashierJpaEntity.getPhoneNumber(),
          cashierJpaEntity.getCreatedAt(),
          cashierJpaEntity.getUpdatedAt());
      case TechnicianJpaEntity technicianJpaEntity -> new Technician(
          technicianJpaEntity.getId(),
          technicianJpaEntity.getUsername(),
          technicianJpaEntity.getPasswordHash(),
          technicianJpaEntity.getFirstName(),
          technicianJpaEntity.getLastName(),
          technicianJpaEntity.getPhoneNumber(),
          technicianJpaEntity.getCreatedAt(),
          technicianJpaEntity.getUpdatedAt(),
          technicianJpaEntity.getAuthorizationId(),
          technicianJpaEntity.getExpirationDate());
      default -> throw new IllegalStateException("Unmapped User Type: " + userJpaEntity.getClass());
    };
  }
}
