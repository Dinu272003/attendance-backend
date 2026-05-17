package com.attendance.management.service;

import com.attendance.management.dto.request.UserRequestDto;
import com.attendance.management.dto.response.UserResponseDto;
import java.util.List;

public interface AdminService {
    UserResponseDto createUser(UserRequestDto userRequestDto);
    List<UserResponseDto> getManagers();
    List<UserResponseDto> getEmployees();
    UserResponseDto updateUser(Long id, UserRequestDto userRequestDto);
    void deleteUser(Long id);
}
