package com.banking.bankingapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginDto {

    @Email(message = "Invalid Email format")
    @NotBlank(message = "user Email is required")
    private String email;

    @NotBlank(message = "Password is required")
    private String password;
}
