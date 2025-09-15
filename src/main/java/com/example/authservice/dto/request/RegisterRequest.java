package com.example.authservice.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class RegisterRequest {

    @NotBlank
    private String userCode;

    @Email
    private String email;

    @NotBlank
    @Size(min = 6,message = "Mật khẩu không được ngắn hơn 6 ký tự")
    private String password;

    @NotBlank
    private String fullName;

    private String phone;

    private LocalDate dob;

    private String address;
}

