package com.acolyptos.mvis.inspection.presentation.inspectionOrder.response;

public record InspectionOrderResponse(

    String referenceCode,
    String queueNumber,
    String queueStatus,
    String testType,
    String classificationType,
    String categoryType,
    String fuelType,
    String hybridType,
    String status,
    String result,
    String ownerName,
    String ownerAddress,

    InspectionOrderVehicleDetailsResponse vehicleDetails,
    InspectionOrderTestLimitsResponse testLimits,

    String encodedAt,
    String completedAt,
    String cancelledAt

) {
}
