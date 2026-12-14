package com.acolyptos.mvis.shared;

public class ApiResponse<T> {

  private boolean success;
  private String message;
  private T data;
  private int httpStatus;

  public static <T> ApiResponse<T> success(T data, String message, int httpStatus) {
    ApiResponse<T> response = new ApiResponse<>();
    response.setSuccess(true);
    response.setMessage(message);
    response.setData(data);
    response.setHttpStatus(httpStatus);

    return response;
  }

  public static <T> ApiResponse<T> error(T data, String message, int httpStatus) {
    ApiResponse<T> response = new ApiResponse<>();
    response.setSuccess(false);
    response.setData(data);
    response.setMessage(message);
    response.setHttpStatus(httpStatus);

    return response;
  }

  public boolean isSuccess() {
    return success;
  }

  private void setSuccess(boolean sucess) {
    this.success = sucess;
  }

  public String getMessage() {
    return message;
  }

  private void setMessage(String message) {
    this.message = message;
  }

  public T getData() {
    return data;
  }

  private void setData(T data) {
    this.data = data;
  }

  public int getHttpStatus() {
    return httpStatus;
  }

  private void setHttpStatus(int httpStatus) {
    this.httpStatus = httpStatus;
  }

}
