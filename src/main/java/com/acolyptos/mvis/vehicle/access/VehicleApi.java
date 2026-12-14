package com.acolyptos.mvis.vehicle.access;

import java.util.UUID;

import com.acolyptos.mvis.vehicle.access.command.VehicleRecordCommand;
import com.acolyptos.mvis.vehicle.access.summary.VehicleRecordSummary;
import com.acolyptos.mvis.vehicle.internal.presentation.lookup.request.VehicleLookupRequest;
import com.acolyptos.mvis.vehicle.internal.presentation.lookup.response.VehicleLookupResponse;

public interface VehicleApi {

  VehicleLookupResponse lookupVehicle(VehicleLookupRequest requestBody);

  VehicleRecordSummary encodeVehicle(VehicleRecordCommand vehicle);

  VehicleRecordSummary retrieveVehicle(UUID id);

}
