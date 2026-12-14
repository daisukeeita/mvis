package com.acolyptos.mvis.vehicle.internal.domain.repository;

import java.util.Optional;
import java.util.UUID;

import com.acolyptos.mvis.vehicle.internal.domain.model.vehicleRecord.VehicleRecord;

public interface VehicleRecordRepositoryInterface {

  VehicleRecord save(VehicleRecord vehicle);

  Optional<VehicleRecord> findById(UUID id);
}
