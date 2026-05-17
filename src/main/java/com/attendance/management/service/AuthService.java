package com.attendance.management.service;

import com.attendance.management.dto.request.LoginRequestDto;
import com.attendance.management.dto.response.UserResponseDto;

public interface AuthService {
    UserResponseDto login(LoginRequestDto loginRequestDto);
}
