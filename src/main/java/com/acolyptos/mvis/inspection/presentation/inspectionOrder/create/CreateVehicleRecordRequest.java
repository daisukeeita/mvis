package com.acolyptos.mvis.inspection.presentation.inspectionOrder.create;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record CreateVehicleRecordRequest(

    @NotNull(message = "Model Year is required.") String modelYear,

    String engineCapacity,

    @NotNull(message = "Body Type is required.") String bodyType,

    @NotNull(message = "Chassis Number is required.") String chassisNumber,

    @NotNull(message = "Engine Number is required.") String engineNumber,

    @NotNull(message = "MV File Number is required.") String mvFileNumber,

    @NotNull(message = "Plate Number is required.") String plateNumber,

    @NotNull(message = "Vehicle Color is required.") String color,

    @NotNull(message = "Vehicle Manufacturer is required.") String manufacturer,

    @NotNull(message = "Vehicle Brand is required.") String brand,

    @NotNull(message = "Vehicle Mileage is required.") String mileage,

    @NotNull(message = "Vehicle Maximum Total Weight is required.") String maximumTotalWeight,

    @NotNull(message = "Date First Registration is required.") String dateFirstRegistration,

    @Valid @NotNull(message = "Vehicle Owner details is required.") CreateVehicleOwnerRequest vehicleOwner,

    @Valid @NotNull(message = "Vehicle Test Limits cannot be null.") CreateVehicleRecordTestLimitsRequest testLimits,

    @Valid @NotNull(message = "Vehicle Other Details cannot be null.") CreateVehicleRecordOtherDetailsRequest otherDetails

) {

}
