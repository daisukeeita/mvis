package com.acolyptos.mvis.user.controller.exception;

public class RoleMismatchException extends RuntimeException {
  public RoleMismatchException(String message) {
    super(message);
  }
}
