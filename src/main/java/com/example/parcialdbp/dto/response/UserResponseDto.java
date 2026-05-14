package com.example.parcialdbp.dto.response;

import jakarta.validation.constraints.Email;
import org.hibernate.validator.constraints.UniqueElements;

public class UserResponseDto {
    private Long id;
    private String username;
    private Email email;
}
