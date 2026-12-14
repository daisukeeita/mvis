package com.acolyptos.mvis.vehicle.access.summary;

import java.util.UUID;

public record VehicleOwnerSummary(
    UUID id,
    String name,
    String address

) {

}
