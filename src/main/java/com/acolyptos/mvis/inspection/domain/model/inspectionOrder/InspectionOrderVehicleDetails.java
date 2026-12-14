package com.acolyptos.mvis.inspection.domain.model.inspectionOrder;

import java.time.LocalDate;

public record InspectionOrderVehicleDetails(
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
    LocalDate dateFirstRegistration

) {
}
