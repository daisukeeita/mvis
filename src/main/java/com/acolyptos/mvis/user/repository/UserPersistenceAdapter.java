package com.acolyptos.mvis.user.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.acolyptos.mvis.user.model.User;
import com.acolyptos.mvis.user.repository.entity.UserJpaEntity;

import jakarta.persistence.EntityNotFoundException;

@Repository
public class UserPersistenceAdapter {

  private final UserJpaRepository userJpaRepository;
  private final UserPersistenceMapper userPersistenceMapper;

  public UserPersistenceAdapter(
      UserJpaRepository userJpaRepository, UserPersistenceMapper userPersistenceMapper) {
    this.userJpaRepository = userJpaRepository;
    this.userPersistenceMapper = userPersistenceMapper;
  }

  public User save(User user) {
    UserJpaEntity jpaEntity = userPersistenceMapper.toEntity(user);
    UserJpaEntity savedEntity = userJpaRepository.saveAndFlush(jpaEntity);

    return userPersistenceMapper.toDomain(savedEntity);
  }

  public User update(Long id, User user) {

    UserJpaEntity existingEntity = userJpaRepository.findById(id).orElseThrow(
        () -> new EntityNotFoundException(
            "User with ID: " + id + " does not exist."));

    UserJpaEntity updatedEntity = userPersistenceMapper.copyInto(user, existingEntity);

    UserJpaEntity savedUpdateEntity = userJpaRepository.saveAndFlush(updatedEntity);

    return userPersistenceMapper.toDomain(savedUpdateEntity);
  }

  public Optional<User> findById(Long id) {
    Optional<UserJpaEntity> jpaEntity = userJpaRepository.findById(id);

    return jpaEntity.map(entity -> userPersistenceMapper.toDomain(entity));
  }

  public Page<User> findAll(Pageable pageable) {

    Page<UserJpaEntity> pagedEntities = userJpaRepository.findAll(pageable);

    return pagedEntities.map(
        entity -> userPersistenceMapper.toDomain(entity));
  }

  public boolean existsByUsername(String username) {
    return userJpaRepository.existsByUsername(username);
  }

}
