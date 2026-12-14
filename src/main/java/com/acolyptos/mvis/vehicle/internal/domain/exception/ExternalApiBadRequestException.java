package com.acolyptos.mvis.vehicle.internal.domain.exception;

public class ExternalApiBadRequestException extends RuntimeException {
  public ExternalApiBadRequestException(String message) {
    super(message);
  }
}
