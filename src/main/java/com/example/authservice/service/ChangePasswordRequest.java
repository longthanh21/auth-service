package com.example.authservice.service;

import jakarta.validation.constraints.Email;
import lombok.Data;

@Data
public class ChangePasswordRequest {

    @Email
    private String email;
    private String oldPassword;
    private String newPassword;
}
