package com.acolyptos.mvis.vehicle.internal.presentation;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.acolyptos.mvis.shared.ApiResponse;
import com.acolyptos.mvis.vehicle.internal.domain.exception.ExternalApiBadRequestException;
import com.acolyptos.mvis.vehicle.internal.domain.exception.ExternalApiServiceUnavailableException;
import com.acolyptos.mvis.vehicle.internal.domain.exception.VehicleNotFoundException;

@RestControllerAdvice(basePackages = "com.acolyptos.mvis.vehicle")
public class VehicleExceptionHandler {

  @ExceptionHandler(VehicleNotFoundException.class)
  @ResponseStatus(HttpStatus.NOT_FOUND)
  public ResponseEntity<ApiResponse<Void>> handleVehicleNotFoundException(
      VehicleNotFoundException exception) {

    ApiResponse<Void> response = ApiResponse.error(
        null,
        exception.getMessage(),
        HttpStatus.NOT_FOUND.value());

    return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(response);
  }

  @ExceptionHandler(ExternalApiBadRequestException.class)
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public ResponseEntity<ApiResponse<Void>> handleExternalApiBadRequestException(
      ExternalApiBadRequestException exception) {

    ApiResponse<Void> response = ApiResponse.error(
        null,
        exception.getMessage(),
        HttpStatus.BAD_REQUEST.value());

    return ResponseEntity.status(HttpStatus.BAD_REQUEST.value()).body(response);

  }

  @ExceptionHandler(ExternalApiServiceUnavailableException.class)
  @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
  public ResponseEntity<ApiResponse<Void>> handleExternalApiServiceUnavailableException(
      ExternalApiServiceUnavailableException exception) {

    ApiResponse<Void> response = ApiResponse.error(
        null,
        exception.getMessage(),
        HttpStatus.SERVICE_UNAVAILABLE.value());

    return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE.value()).body(response);
  }
}
