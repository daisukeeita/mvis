package com.acolyptos.mvis.user.controller;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.acolyptos.mvis.shared.ApiResponse;
import com.acolyptos.mvis.user.controller.request.create.CreateUserRequest;
import com.acolyptos.mvis.user.controller.request.update.UpdateUserRequest;
import com.acolyptos.mvis.user.controller.response.UserResponse;
import com.acolyptos.mvis.user.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/users")
final class UserController {

  private final UserService userService;

  public UserController(UserService userService) {
    this.userService = userService;
  }

  @PostMapping
  public ResponseEntity<ApiResponse<UserResponse>> createAndSaveUser(@Valid @RequestBody CreateUserRequest request) {
    UserResponse createdUser = userService.create(request);

    ApiResponse<UserResponse> response = ApiResponse.success(
        createdUser,
        "User created successfully.",
        HttpStatus.CREATED.value());

    return ResponseEntity.status(HttpStatus.CREATED.value()).body(response);
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<UserResponse>> findAndUpdateUser(
      @PathVariable("id") Long id,
      @Valid @RequestBody UpdateUserRequest request) {

    UserResponse updatedUser = userService.update(id, request);

    ApiResponse<UserResponse> response = ApiResponse.success(
        updatedUser,
        "User updated successfully.",
        HttpStatus.OK.value());

    return ResponseEntity.status(HttpStatus.OK.value()).body(response);

  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<UserResponse>> findUser(@PathVariable("id") Long id) {
    UserResponse foundUser = userService.get(id);

    ApiResponse<UserResponse> response = ApiResponse.success(
        foundUser,
        "User found successfully.",
        HttpStatus.FOUND.value());

    return ResponseEntity.status(HttpStatus.FOUND.value()).body(response);

  }

  @GetMapping
  public ResponseEntity<ApiResponse<Page<UserResponse>>> list(
      @RequestParam(value = "page", defaultValue = "0") int page,
      @RequestParam(value = "size", defaultValue = "10") int size) {

    Page<UserResponse> pagedUsers = userService.getPaginated(page, size);

    ApiResponse<Page<UserResponse>> response = ApiResponse.success(
        pagedUsers,
        "Users found successfully.",
        HttpStatus.FOUND.value());

    return ResponseEntity.status(HttpStatus.FOUND.value()).body(response);
  }
}
