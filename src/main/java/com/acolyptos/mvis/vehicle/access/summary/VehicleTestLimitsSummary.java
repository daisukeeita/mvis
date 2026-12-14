package com.acolyptos.mvis.vehicle.access.summary;

public record VehicleTestLimitsSummary(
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
