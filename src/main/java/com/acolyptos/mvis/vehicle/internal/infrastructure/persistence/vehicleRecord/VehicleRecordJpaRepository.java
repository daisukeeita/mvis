package com.acolyptos.mvis.vehicle.internal.infrastructure.persistence.vehicleRecord;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.acolyptos.mvis.vehicle.internal.infrastructure.persistence.vehicleRecord.entity.VehicleRecordJpaEntity;

public interface VehicleRecordJpaRepository extends JpaRepository<VehicleRecordJpaEntity, UUID> {

  Optional<VehicleRecordJpaEntity> findByPlateNumber(String plateNumber);

  Optional<VehicleRecordJpaEntity> findByMvFileNumber(String mvFileNumber);

  Optional<VehicleRecordJpaEntity> findByEngineNumber(String engineNumber);

  Optional<VehicleRecordJpaEntity> findByChassisNumber(String chassisNumber);

  boolean existsByPlateNumber(String plateNumber);

  boolean existsByMvFileNumber(String mvFileNumber);

  boolean existsByEngineNumber(String engineNumber);

  boolean existsByChassisNumber(String chassisNumber);
}
