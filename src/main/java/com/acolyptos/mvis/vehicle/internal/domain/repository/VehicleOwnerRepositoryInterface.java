package com.acolyptos.mvis.vehicle.internal.domain.repository;

import java.util.Optional;

import com.acolyptos.mvis.vehicle.internal.domain.model.vehicleOwner.VehicleOwner;

public interface VehicleOwnerRepositoryInterface {

  VehicleOwner save(VehicleOwner owner);

  Optional<VehicleOwner> findByName(String name);
}
