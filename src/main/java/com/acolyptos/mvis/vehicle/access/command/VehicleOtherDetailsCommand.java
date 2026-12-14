package com.acolyptos.mvis.vehicle.access.command;

public record VehicleOtherDetailsCommand(
    String category,
    String historicVehicle,
    String equivalentInertia,
    String circulationDate,
    String tractionType,
    String numberOfAxes,
    String vin,
    String turbo,
    String presenceOfCatalyticConverter

) {
}
