package com.attendance.management.service.impl;

import com.attendance.management.dto.request.LoginRequestDto;
import com.attendance.management.dto.response.UserResponseDto;
import com.attendance.management.entity.User;
import com.attendance.management.exception.ResourceNotFoundException;
import com.attendance.management.repository.UserRepository;
import com.attendance.management.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;

    @Override
    public UserResponseDto login(LoginRequestDto loginRequestDto) {
        User user = userRepository.findByEmail(loginRequestDto.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("Invalid email or password"));

        if (!user.getPassword().equals(loginRequestDto.getPassword())) {
            throw new ResourceNotFoundException("Invalid email or password");
        }

        return UserResponseDto.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .userRole(user.getUserRole())
                .projectName(user.getProject() != null ? user.getProject().getName() : null)
                .build();
    }
}
