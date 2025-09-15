package com.example.authservice.controller;

import com.example.authservice.dto.request.*;
import com.example.authservice.dto.response.LoginResponse;
import com.example.authservice.service.AuthService;
import com.example.authservice.service.ChangePasswordRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody @Valid RegisterRequest request) {
        authService.register(request);
        return ResponseEntity.ok("Đăng ký thành công. Vui lòng kiểm tra email để xác thực OTP.");
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<String> verifyOtp(@RequestBody @Valid VerifyRequest request) {
        authService.verify(request);
        return ResponseEntity.ok("Xác thực email thành công. Tài khoản đã được kích hoạt.");
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/send-back-otp")
    public ResponseEntity<String> sendBackOtp(@Valid @RequestBody SendBackOtpRequest request){
        authService.sendBackOtp(request);
        return ResponseEntity.ok("Đã gửi lại mã OTP thành công. Vui lòng kiểm tra email để xác thực lại OTP.");
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(@Valid @RequestBody ForgotPasswordRequest request){
        authService.forgotPassword(request);
        return ResponseEntity.ok("Đã gửi mã OTP về email. Vui lòng lấy OTP mới nhất để thực hiện tạo mật khẩu mới.");
    }

    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@Valid @RequestBody ResetPasswordRequest request){
        authService.resetPassword(request);
        return ResponseEntity.ok("Đã tạo mật khẩu mới thành công. Vui lòng ghi nhớ thật kỹ mật khẩu mới.");
    }

    @PostMapping("/change-password")
    public ResponseEntity<String> changePassword(@Valid @RequestBody ChangePasswordRequest request){

        String currentUserEmail = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        authService.changePassword(request, currentUserEmail);
        return ResponseEntity.ok("Đổi mật khẩu thành công.");
    }
}

