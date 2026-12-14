package com.acolyptos.mvis.vehicle.internal.infrastructure.persistence.vehicleOwner;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.acolyptos.mvis.vehicle.internal.infrastructure.persistence.vehicleOwner.entity.VehicleOwnerJpaEntity;

public interface VehicleOwnerJpaRepository extends JpaRepository<VehicleOwnerJpaEntity, UUID> {

  Optional<VehicleOwnerJpaEntity> findByName(String name);

}
