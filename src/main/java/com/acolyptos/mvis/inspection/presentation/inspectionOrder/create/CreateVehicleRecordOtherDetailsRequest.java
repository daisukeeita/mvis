package com.acolyptos.mvis.inspection.presentation.inspectionOrder.create;

import jakarta.validation.constraints.NotNull;

public record CreateVehicleRecordOtherDetailsRequest(
    @NotNull(message = "Vehicle Category is required.") String category,

    String historicVehicle,

    String equivalentInertia,

    @NotNull(message = "Vehicle Circulation Date is required.") String circulationDate,

    String tractionType,

    String numberOfAxes,

    String vin,

    String turbo,

    String presenceOfCatalyticConverter

) {
}
