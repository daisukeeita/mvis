package com.acolyptos.mvis.inspection.presentation.inspectionOrder.create;

import jakarta.validation.constraints.NotNull;

public record CreateVehicleOwnerRequest(

    @NotNull(message = "Vehicle Owner Name is required.") String name,

    @NotNull(message = "Vehicle Owner Address is required.") String address

) {
}
