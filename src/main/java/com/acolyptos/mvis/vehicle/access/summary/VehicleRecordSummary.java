package com.acolyptos.mvis.vehicle.access.summary;

import java.time.LocalDate;
import java.util.UUID;

public record VehicleRecordSummary(
    UUID id,
    String plateNumber,
    String mvFileNumber,
    String chassisNumber,
    String engineNumber,
    String bodyType,
    String color,
    String manufacturer,
    String brand,
    Integer modelYear,
    Integer engineCapacity,
    Integer mileage,
    Integer maximumTotalWeight,
    LocalDate dateFirstRegistration,
    VehicleOwnerSummary ownerDetails,
    VehicleTestLimitsSummary testLimits

) {

}
