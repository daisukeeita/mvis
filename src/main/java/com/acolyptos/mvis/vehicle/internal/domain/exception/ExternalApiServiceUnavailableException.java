package com.acolyptos.mvis.vehicle.internal.domain.exception;

public class ExternalApiServiceUnavailableException extends RuntimeException {

  public ExternalApiServiceUnavailableException(String message) {
    super(message);
  }
}
