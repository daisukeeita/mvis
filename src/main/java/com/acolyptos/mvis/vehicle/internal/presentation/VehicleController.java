package com.acolyptos.mvis.vehicle.internal.presentation;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.acolyptos.mvis.shared.ApiResponse;
import com.acolyptos.mvis.vehicle.internal.application.service.VehicleService;
import com.acolyptos.mvis.vehicle.internal.presentation.lookup.request.VehicleLookupRequest;
import com.acolyptos.mvis.vehicle.internal.presentation.lookup.response.VehicleLookupResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/v1/vehicle")
public class VehicleController {

  private final VehicleService vehicleService;

  public VehicleController(VehicleService vehicleService) {
    this.vehicleService = vehicleService;
  }

  @PostMapping("/lookup")
  @ResponseStatus(HttpStatus.FOUND)
  public ApiResponse<VehicleLookupResponse> lookupVehicle(
      @Valid @RequestBody VehicleLookupRequest request) {

    VehicleLookupResponse responseDto = vehicleService.lookupVehicle(request);

    return ApiResponse.success(
        responseDto,
        "Vehicle record retrieved successfully.",
        HttpStatus.FOUND.value());
  }
}
