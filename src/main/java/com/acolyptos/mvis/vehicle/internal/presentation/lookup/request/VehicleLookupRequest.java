package com.acolyptos.mvis.vehicle.internal.presentation.lookup.request;

import jakarta.validation.constraints.NotNull;

public record VehicleLookupRequest(
    @NotNull(message = "Plate Number cannot be null.") String plate_no,
    @NotNull(message = "MV File Number cannot be null.") String mv_file_no,
    @NotNull(message = "Engine Number cannot be null.") String engine_no,
    @NotNull(message = "Chassis Number cannot be null.") String chassis_no

) {
}
