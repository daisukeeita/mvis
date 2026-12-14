package com.acolyptos.mvis.vehicle.internal.presentation.lookup.response;

public record VehicleLookupOtherDetails(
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
