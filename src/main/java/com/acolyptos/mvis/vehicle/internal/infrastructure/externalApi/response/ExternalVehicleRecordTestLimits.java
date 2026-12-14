package com.acolyptos.mvis.vehicle.internal.infrastructure.externalApi.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ExternalVehicleRecordTestLimits(
    @JsonProperty("light_intensity") String lightIntensity,
    @JsonProperty("brake_service_eff") String brakeServiceEff,
    @JsonProperty("brake_parking_eff") String brakeParkingEff,
    @JsonProperty("brake_service_diff") String brakeServiceDiff,
    @JsonProperty("sideslip_deviation") String sideslipDeviation,
    @JsonProperty("suspension_deviation") String suspensionDeviation,
    @JsonProperty("speed_deviation") String speedDeviation,
    @JsonProperty("sound_level") String soundLevel,
    @JsonProperty("emission_hc") String emissionHc,
    @JsonProperty("emission_co") String emissionCo,
    @JsonProperty("opacity_k") String opacityK

) {
}
