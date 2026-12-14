package com.acolyptos.mvis.inspection.presentation.inspectionOrder.response;

import java.time.LocalDate;

public record InspectionOrderVehicleDetailsResponse(
    String plateNumber,
    String mvFileNumber,
    String engineNumber,
    String chassisNumber,
    String manufacturer,
    String brand,
    String bodyType,
    String color,
    Integer modelYear,
    Integer engineCapacity,
    Integer mileage,
    Integer maximumTotalWeight,
    LocalDate dateFirstRegistration

) {
}
