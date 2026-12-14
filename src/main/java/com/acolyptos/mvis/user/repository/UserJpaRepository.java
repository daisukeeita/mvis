package com.acolyptos.mvis.user.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.acolyptos.mvis.user.repository.entity.UserJpaEntity;

public interface UserJpaRepository extends JpaRepository<UserJpaEntity, Long> {

  Optional<UserJpaEntity> findByUsername(String username);

  boolean existsByUsername(String username);
}
