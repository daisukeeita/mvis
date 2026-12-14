package com.acolyptos.mvis.user.controller.exception;

public class AuthorizationIdMismatchException extends RuntimeException {
  public AuthorizationIdMismatchException(String message) {
    super(message);
  }
}
