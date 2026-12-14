package com.acolyptos.mvis.vehicle.internal.presentation.lookup.response;

public record VehicleLookupResponse(
    String fuelType,
    String modelYear,
    String engineCapacity,
    String categoryType,
    String chassis,
    String engine,
    String mvFileNo,
    String color,
    String licensePlate,
    String manufacturer,
    String brand,
    String mileage,
    String maximumTotalWeight,
    String dateFirstRegistration,
    VehicleLookupTestLimits testLimit,
    VehicleLookupOtherDetails otherDetails

) {

}
