package com.example.authservice.dto.request;

import jakarta.validation.constraints.Email;
import lombok.Data;

@Data
public class ResetPasswordRequest {

    @Email
    private String email;
    private String otpCode;
    private String newPassword;
}
