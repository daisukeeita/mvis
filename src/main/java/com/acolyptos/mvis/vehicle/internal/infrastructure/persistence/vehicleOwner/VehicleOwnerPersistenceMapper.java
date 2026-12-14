package com.acolyptos.mvis.vehicle.internal.infrastructure.persistence.vehicleOwner;

import org.springframework.stereotype.Component;

import com.acolyptos.mvis.vehicle.internal.domain.model.vehicleOwner.VehicleOwner;
import com.acolyptos.mvis.vehicle.internal.infrastructure.persistence.vehicleOwner.entity.VehicleOwnerJpaEntity;

@Component
public class VehicleOwnerPersistenceMapper {

  public VehicleOwnerJpaEntity toEntity(VehicleOwner owner) {

    VehicleOwnerJpaEntity entity = new VehicleOwnerJpaEntity(
        owner.getName(),
        owner.getAddress());

    return entity;
  }

  public VehicleOwner toDomain(VehicleOwnerJpaEntity owner) {

    VehicleOwner domain = new VehicleOwner(
        owner.getId(),
        owner.getName(),
        owner.getAddress());

    return domain;
  }
}
