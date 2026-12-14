package com.acolyptos.mvis.user.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.acolyptos.mvis.shared.ApiResponse;
import com.acolyptos.mvis.user.controller.exception.AuthorizationIdMismatchException;
import com.acolyptos.mvis.user.controller.exception.RoleMismatchException;

@RestControllerAdvice(basePackages = "com.acolyptos.mvis.user")
class UserExceptionHandler {

  @ExceptionHandler(RoleMismatchException.class)
  @ResponseStatus(HttpStatus.CONFLICT)
  public ResponseEntity<ApiResponse<Void>> handleRoleMisMatchException(
      RoleMismatchException exception) {

    ApiResponse<Void> response = ApiResponse.error(
        null,
        exception.getMessage(),
        HttpStatus.CONFLICT.value());

    return ResponseEntity.status(HttpStatus.CONFLICT.value()).body(response);
  }

  @ExceptionHandler(AuthorizationIdMismatchException.class)
  @ResponseStatus(HttpStatus.CONFLICT)
  public ResponseEntity<ApiResponse<Void>> handleAuthorizationIdMisMatchException(
      AuthorizationIdMismatchException exception) {

    ApiResponse<Void> response = ApiResponse.error(
        null,
        exception.getMessage(),
        HttpStatus.CONFLICT.value());

    return ResponseEntity.status(HttpStatus.CONFLICT.value()).body(response);
  }
}
