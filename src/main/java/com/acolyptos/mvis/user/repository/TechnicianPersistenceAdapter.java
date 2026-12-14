package com.acolyptos.mvis.user.repository;

import org.springframework.stereotype.Repository;

@Repository
public class TechnicianPersistenceAdapter {

  private final TechnicianJpaRepository technicianJpaRepository;

  public TechnicianPersistenceAdapter(TechnicianJpaRepository technicianJpaRepository) {
    this.technicianJpaRepository = technicianJpaRepository;
  }

  public boolean existsByAuthorizationId(String authorizationId) {
    return technicianJpaRepository.existsByAuthorizationId(authorizationId);
  }

}
