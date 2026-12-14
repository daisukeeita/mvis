package com.acolyptos.mvis.inspection.presentation.inspectionOrder.create;

import jakarta.validation.constraints.NotNull;

public record CreateVehicleRecordTestLimitsRequest(
    @NotNull(message = "Light Intensity Test Limit is required.") String lightIntensity,

    @NotNull(message = "Brake Service Efficiency Test Limit is required.") String brakeServiceEff,

    @NotNull(message = "Brake Parking Efficiency Test Limit is required.") String brakeParkingEff,

    @NotNull(message = "Brake Service Difference Test Limit is required.") String brakeServiceDiff,

    @NotNull(message = "Sideslip Deviation Test Limit is required.") String sideslipDeviation,

    @NotNull(message = "Suspension Deviation Test Limit is required.") String suspensionDeviation,

    @NotNull(message = "Speed Deviation Test Limit is required.") String speedDeviation,

    @NotNull(message = "Sound Level Test Limit is required.") String soundLevel,

    String emissionHc,

    String emissionCo,

    String opacityK

) {
}
