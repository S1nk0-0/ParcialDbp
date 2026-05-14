package com.example.parcialdbp.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class UserRequestDto {
    @NotBlank
    private String username;

    @Email
    @NotBlank
    private Email email;

    @NotBlank
    private String password;
}
