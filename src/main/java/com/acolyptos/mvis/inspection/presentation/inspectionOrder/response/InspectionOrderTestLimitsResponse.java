package com.acolyptos.mvis.inspection.presentation.inspectionOrder.response;

public record InspectionOrderTestLimitsResponse(
    String lightIntensity,
    String brakeServiceEff,
    String brakeParkingEff,
    String brakeServiceDiff,
    String sideslipDeviation,
    String suspensionDeviation,
    String speedDeviation,
    String soundLevel,
    String emissionHc,
    String emissionCo,
    String opacityK

) {
}
