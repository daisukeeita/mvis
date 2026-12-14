package com.acolyptos.mvis.user.service;

import java.time.OffsetDateTime;

import org.hibernate.exception.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.acolyptos.mvis.shared.AppTime;
import com.acolyptos.mvis.user.controller.UserPresentationMapper;
import com.acolyptos.mvis.user.controller.exception.AuthorizationIdMismatchException;
import com.acolyptos.mvis.user.controller.exception.RoleMismatchException;
import com.acolyptos.mvis.user.controller.request.create.CreateTechnicianRequest;
import com.acolyptos.mvis.user.controller.request.create.CreateUserRequest;
import com.acolyptos.mvis.user.controller.request.update.UpdateTechnicianRequest;
import com.acolyptos.mvis.user.controller.request.update.UpdateUserRequest;
import com.acolyptos.mvis.user.controller.response.UserResponse;
import com.acolyptos.mvis.user.model.Technician;
import com.acolyptos.mvis.user.model.User;
import com.acolyptos.mvis.user.repository.TechnicianPersistenceAdapter;
import com.acolyptos.mvis.user.repository.UserPersistenceAdapter;

import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;

@Service
public class UserService {

  private final static Logger LOGGER = LoggerFactory.getLogger(UserService.class);

  private UserPersistenceAdapter userPersistenceAdapter;
  private TechnicianPersistenceAdapter technicianPersistenceAdapter;
  private UserPresentationMapper userPresentationMapper;

  public UserService(
      UserPersistenceAdapter userPersistenceAdapter,
      TechnicianPersistenceAdapter technicianPersistenceAdapter,
      UserPresentationMapper userPresentationMapper) {
    this.userPersistenceAdapter = userPersistenceAdapter;
    this.technicianPersistenceAdapter = technicianPersistenceAdapter;
    this.userPresentationMapper = userPresentationMapper;
  }

  @Transactional
  public UserResponse create(CreateUserRequest request) {

    LOGGER.info("Creating user for {}", request.firstName());

    if (request instanceof CreateTechnicianRequest technicianRequest) {
      String authId = technicianRequest.authorizationId();

      if (technicianPersistenceAdapter.existsByAuthorizationId(authId))
        throw new EntityExistsException(
            "Authorization ID: " + "'" + authId + "'" + " is already registered.");
    }

    try {
      User createdUser = userPresentationMapper.toDomain(request);

      User savedUser = userPersistenceAdapter.save(createdUser);

      OffsetDateTime createdAt = savedUser.getCreatedAt().atZone(AppTime.MANILA_TIME).toOffsetDateTime();
      OffsetDateTime updatedAt = savedUser.getUpdatedAt().atZone(AppTime.MANILA_TIME).toOffsetDateTime();

      LOGGER.info("User with id={} created successfully.", savedUser.getId());

      return userPresentationMapper.toResponse(savedUser, createdAt, updatedAt);

    } catch (DataIntegrityViolationException exception) {
      if (exception.getCause() instanceof ConstraintViolationException cve &&
          "users_username_key".equals(cve.getConstraintName())) {
        throw new EntityExistsException(
            "Username: " + "'" + request.username() + "'" + " is already taken.");
      }

      if (exception.getCause() instanceof ConstraintViolationException cve
          && "users_phone_number_key".equals(cve.getConstraintName())) {
        throw new EntityExistsException(
            "Phone Number: " + request.phoneNumber() + " already registered.");
      }

      throw exception;
    }
  }

  @Transactional
  public UserResponse update(Long id, UpdateUserRequest request) {

    LOGGER.info("Retrieving a user.");

    User existingUser = getById(id);

    if (existingUser.role() != request.role()) {
      throw new RoleMismatchException(
          "Existing role " + existingUser.role() + " does not match to the requested role " +
              request.role() + ".");
    }

    if (request instanceof UpdateTechnicianRequest technicianRequest) {

      if (!((Technician) existingUser).getAuthorizationId().equals(
          technicianRequest.authorizationId())) {

        throw new AuthorizationIdMismatchException(
            "Existing Authorization ID: " + ((Technician) existingUser).getAuthorizationId() +
                " does not match to the request Authorization ID: " + technicianRequest.authorizationId() + ".");
      }
    }

    LOGGER.info("Retrieved successfully. Updating the user.");

    try {
      User updatedExistingUser = userPresentationMapper
          .updateExistingUser(existingUser, request);

      User savedUpdatedUser = userPersistenceAdapter
          .update(updatedExistingUser.getId(), updatedExistingUser);

      OffsetDateTime createdAt = savedUpdatedUser
          .getCreatedAt()
          .atZone(AppTime.MANILA_TIME).toOffsetDateTime();
      OffsetDateTime updatedAt = savedUpdatedUser
          .getUpdatedAt()
          .atZone(AppTime.MANILA_TIME).toOffsetDateTime();

      LOGGER.info("User updated successfully.");

      return userPresentationMapper.toResponse(
          savedUpdatedUser,
          createdAt,
          updatedAt);

    } catch (DataIntegrityViolationException exception) {
      if (exception.getCause() instanceof ConstraintViolationException cve &&
          "users_username_key".equals(cve.getConstraintName())) {
        throw new EntityExistsException(
            "Username: " + "'" + request.username() + "'" + " is already taken.");
      }

      if (exception.getCause() instanceof ConstraintViolationException cve
          && "users_phone_number_key".equals(cve.getConstraintName())) {
        throw new EntityExistsException(
            "Phone Number: " + request.phoneNumber() + " already registered.");
      }

      throw exception;
    }

  }

  @Transactional(readOnly = true)
  public Page<UserResponse> getPaginated(int page, int size) {
    Pageable pageable = PageRequest.of(page, size);

    Page<User> pagedUsers = userPersistenceAdapter.findAll(pageable);

    return pagedUsers.map(
        user -> userPresentationMapper.toResponse(
            user,
            user.getCreatedAt().atZone(AppTime.MANILA_TIME).toOffsetDateTime(),
            user.getUpdatedAt().atZone(AppTime.MANILA_TIME).toOffsetDateTime()));
  }

  @Transactional(readOnly = true)
  public UserResponse get(Long id) {
    User existingUser = getById(id);

    OffsetDateTime createdAt = existingUser
        .getCreatedAt()
        .atZone(AppTime.MANILA_TIME).toOffsetDateTime();
    OffsetDateTime updatedAt = existingUser
        .getUpdatedAt()
        .atZone(AppTime.MANILA_TIME).toOffsetDateTime();

    return userPresentationMapper.toResponse(
        existingUser,
        createdAt,
        updatedAt);
  }

  @Transactional(readOnly = true)
  private User getById(Long id) {
    return userPersistenceAdapter.findById(id)
        .orElseThrow(
            () -> new EntityNotFoundException(
                "User with ID: " + id + " does not exist."));
  }
}
