package com.acolyptos.mvis.vehicle.access.command;

public record VehicleRecordCommand(
    String fuelType,
    String hybridType,
    String modelYear,
    String engineCapacity,
    String categoryType,
    String chassisNumber,
    String engineNumber,
    String mvFileNumber,
    String plateNumber,
    String color,
    String manufacturer,
    String brand,
    String mileage,
    String maximumTotalWeight,
    String dateFirstRegistration,
    VehicleOwnerCommand ownerDetails,
    VehicleTestLimitsCommand testLimits,
    VehicleOtherDetailsCommand otherDetails

) {
}
