package com.acolyptos.mvis.vehicle.internal.infrastructure.persistence.vehicleOwner;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.acolyptos.mvis.vehicle.internal.domain.model.vehicleOwner.VehicleOwner;
import com.acolyptos.mvis.vehicle.internal.domain.repository.VehicleOwnerRepositoryInterface;
import com.acolyptos.mvis.vehicle.internal.infrastructure.persistence.vehicleOwner.entity.VehicleOwnerJpaEntity;

@Repository
public class VehicleOwnerPersistenceAdapter implements VehicleOwnerRepositoryInterface {

  private final VehicleOwnerJpaRepository vehicleOwnerJpaRepository;
  private final VehicleOwnerPersistenceMapper vehicleOwnerPersistenceMapper;

  public VehicleOwnerPersistenceAdapter(
      VehicleOwnerJpaRepository vehicleOwnerJpaRepository,
      VehicleOwnerPersistenceMapper vehicleOwnerPersistenceMapper) {
    this.vehicleOwnerJpaRepository = vehicleOwnerJpaRepository;
    this.vehicleOwnerPersistenceMapper = vehicleOwnerPersistenceMapper;
  }

  @Override
  public VehicleOwner save(VehicleOwner owner) {

    VehicleOwnerJpaEntity ownerEntity = vehicleOwnerPersistenceMapper.toEntity(owner);

    VehicleOwnerJpaEntity savedOwner = vehicleOwnerJpaRepository.saveAndFlush(ownerEntity);

    return vehicleOwnerPersistenceMapper.toDomain(savedOwner);
  }

  @Override
  public Optional<VehicleOwner> findByName(String name) {

    Optional<VehicleOwnerJpaEntity> ownerEntity = vehicleOwnerJpaRepository.findByName(name);

    return ownerEntity.map(entity -> vehicleOwnerPersistenceMapper.toDomain(entity));
  }
}
