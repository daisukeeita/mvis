package com.acolyptos.mvis.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.acolyptos.mvis.user.repository.entity.TechnicianJpaEntity;

public interface TechnicianJpaRepository extends JpaRepository<TechnicianJpaEntity, Long> {

  boolean existsByAuthorizationId(String authorizationId);
}
