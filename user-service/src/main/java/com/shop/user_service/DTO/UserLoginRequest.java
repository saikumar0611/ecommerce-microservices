package com.shop.user_service.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class UserLoginRequest {

    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid Email")
    private String email;

    @NotBlank(message = "password is Required")
    private String password;
}
