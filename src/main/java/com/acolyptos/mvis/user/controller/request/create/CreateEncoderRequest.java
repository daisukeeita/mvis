package com.acolyptos.mvis.user.controller.request.create;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public final record CreateEncoderRequest(
    @NotBlank(message = "Username is required.") @Size(min = 2, max = 100, message = "Username must be between {min} and {max} characters long.") String username,

    @NotBlank(message = "Password is required.") @Size(min = 5, message = "Password should be at least {min} characters long.") String password,

    @NotBlank(message = "First name is required.") @Size(max = 100, message = "First name can only accept up to {max} characters.") String firstName,

    @NotBlank(message = "Last name is required.") @Size(max = 100, message = "Last name can only accept up to {max} characters.") String lastName,

    @NotBlank(message = "Phone Number is required.") @Size(min = 8, max = 20, message = "Phone number must be between {min} and {max} characters long.") String phoneNumber)
    implements CreateUserRequest {
}
