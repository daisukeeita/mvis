package com.acolyptos.mvis.shared;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(EntityExistsException.class)
  @ResponseStatus(HttpStatus.CONFLICT)
  public ResponseEntity<ApiResponse<Void>> handleEntityAlreadyExistsException(
      EntityExistsException exception) {

    ApiResponse<Void> response = ApiResponse.error(
        null,
        exception.getMessage(),
        HttpStatus.CONFLICT.value());

    return ResponseEntity.status(HttpStatus.CONFLICT.value()).body(response);
  }

  @ExceptionHandler(EntityNotFoundException.class)
  @ResponseStatus(HttpStatus.CONFLICT)
  public ResponseEntity<ApiResponse<Void>> handleEntityNotFoundException(
      EntityNotFoundException exception) {

    ApiResponse<Void> response = ApiResponse.error(
        null,
        exception.getMessage(),
        HttpStatus.CONFLICT.value());

    return ResponseEntity.status(HttpStatus.CONFLICT.value()).body(response);
  }

  // TODO: Update the Invalid Id Type Exception here
  // TODO: Add a checker if the "role" is included on JSON request
  @ExceptionHandler(HttpMessageNotReadableException.class)
  public ResponseEntity<ApiResponse<Void>> handleHttpMessageNotReadableException(
      HttpMessageNotReadableException exception) {

    ApiResponse<Void> response = ApiResponse.error(
        null,
        exception.getMessage(),
        HttpStatus.BAD_REQUEST.value());

    return ResponseEntity.status(HttpStatus.BAD_REQUEST.value()).body(response);
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ApiResponse<Map<String, String>>> handleValidationException(
      MethodArgumentNotValidException exception) {

    Map<String, String> errors = new HashMap<>();

    exception.getBindingResult().getAllErrors().forEach((error) -> {
      String fieldName = ((FieldError) error).getField();
      String errorMessage = error.getDefaultMessage();

      errors.put(fieldName, errorMessage);
    });

    ApiResponse<Map<String, String>> response = ApiResponse.error(
        errors,
        "Validation failed for one or more data received.",
        HttpStatus.BAD_REQUEST.value());

    return ResponseEntity.status(HttpStatus.BAD_REQUEST.value()).body(response);
  }
}
