package com.acolyptos.mvis.vehicle.internal.infrastructure.externalApi.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ExternalVehicleRecordResponse(
    @JsonProperty("Inspection_ID") String inspectionId,
    @JsonProperty("Purpose") String purpose,
    @JsonProperty("Vehicle_Information") ExternalVehicleRecordInformation vehicleInformation,
    @JsonProperty("Test_Limits") ExternalVehicleRecordTestLimits testLimits

) {
}
