package com.acolyptos.mvis.vehicle.internal.infrastructure.persistence.vehicleRecord;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Repository;

import com.acolyptos.mvis.vehicle.internal.domain.model.vehicleRecord.VehicleRecord;
import com.acolyptos.mvis.vehicle.internal.domain.repository.VehicleRecordRepositoryInterface;
import com.acolyptos.mvis.vehicle.internal.infrastructure.persistence.vehicleOwner.VehicleOwnerJpaRepository;
import com.acolyptos.mvis.vehicle.internal.infrastructure.persistence.vehicleOwner.entity.VehicleOwnerJpaEntity;
import com.acolyptos.mvis.vehicle.internal.infrastructure.persistence.vehicleRecord.entity.VehicleRecordJpaEntity;

@Repository
public class VehicleRecordPersistenceAdapter implements VehicleRecordRepositoryInterface {

  private final VehicleRecordJpaRepository vehicleRecordJpaRepository;
  private final VehicleOwnerJpaRepository vehicleOwnerJpaRepository;
  private final VehicleRecordPersistenceMapper vehicleRecordPersistenceMapper;

  public VehicleRecordPersistenceAdapter(
      VehicleRecordJpaRepository vehicleJpaRepository,
      VehicleOwnerJpaRepository vehicleOwnerJpaRepository,
      VehicleRecordPersistenceMapper vehiclePersistenceMapper) {
    this.vehicleRecordJpaRepository = vehicleJpaRepository;
    this.vehicleOwnerJpaRepository = vehicleOwnerJpaRepository;
    this.vehicleRecordPersistenceMapper = vehiclePersistenceMapper;
  }

  public VehicleRecord save(VehicleRecord vehicle) {

    VehicleOwnerJpaEntity referencedOwner = vehicleOwnerJpaRepository
        .getReferenceById(vehicle.getOwner().getId());

    VehicleRecordJpaEntity vehicleEntity = vehicleRecordPersistenceMapper
        .toEntity(vehicle, referencedOwner);

    VehicleRecordJpaEntity savedEntity = vehicleRecordJpaRepository.saveAndFlush(vehicleEntity);

    return vehicleRecordPersistenceMapper.toDomain(savedEntity);
  }

  public Optional<VehicleRecord> findById(UUID id) {
    Optional<VehicleRecordJpaEntity> vehicleEntity = vehicleRecordJpaRepository.findById(id);

    return vehicleEntity.map(
        entity -> vehicleRecordPersistenceMapper.toDomain(entity));
  }
}
