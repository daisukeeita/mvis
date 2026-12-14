package com.acolyptos.mvis.inspection.presentation.inspectionOrder.create;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record CreateInspectionOrderRequest(
    @NotNull(message = "Test Type is required.") String testType,

    @NotNull(message = "Classification Type is required.") String classificationType,

    @NotNull(message = "Category Type is required.") String categoryType,

    @NotNull(message = "Fuel Type is required.") String fuelType,

    String hybridType,

    @Valid @NotNull(message = "Vehicle Record details is requied.") CreateVehicleRecordRequest vehicleRecord

) {

}
