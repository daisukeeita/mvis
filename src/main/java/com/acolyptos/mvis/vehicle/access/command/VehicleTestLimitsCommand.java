package com.acolyptos.mvis.vehicle.access.command;

public record VehicleTestLimitsCommand(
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
