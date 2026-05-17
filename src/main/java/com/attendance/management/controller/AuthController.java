package com.attendance.management.controller;

import com.attendance.management.dto.request.LoginRequestDto;
import com.attendance.management.dto.response.ApiResponse;
import com.attendance.management.dto.response.UserResponseDto;
import com.attendance.management.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<UserResponseDto>> login(@Valid @RequestBody LoginRequestDto loginRequestDto) {
        UserResponseDto response = authService.login(loginRequestDto);
        return ResponseEntity.ok(ApiResponse.success("Login successful", response));
    }
}
