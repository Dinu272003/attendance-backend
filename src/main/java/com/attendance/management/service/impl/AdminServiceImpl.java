package com.attendance.management.service.impl;

import com.attendance.management.dto.request.UserRequestDto;
import com.attendance.management.dto.response.UserResponseDto;
import com.attendance.management.entity.Project;
import com.attendance.management.entity.User;
import com.attendance.management.enums.UserRole;
import com.attendance.management.exception.ResourceNotFoundException;
import com.attendance.management.repository.ProjectRepository;
import com.attendance.management.repository.UserRepository;
import com.attendance.management.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final UserRepository userRepository;
    private final ProjectRepository projectRepository;

    @Override
    public UserResponseDto createUser(UserRequestDto dto) {
        Project project = projectRepository.findById(dto.getProjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));

        User user = User.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .password(dto.getPassword())
                .userRole(dto.getUserRole())
                .project(project)
                .build();
        return mapToDto(userRepository.save(user));
    }

    @Override
    public List<UserResponseDto> getManagers() {
        return userRepository.findAllByUserRole(UserRole.MANAGER).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<UserResponseDto> getEmployees() {
        return userRepository.findAllByUserRole(UserRole.EMPLOYEE).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public UserResponseDto updateUser(Long id, UserRequestDto dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Project project = projectRepository.findById(dto.getProjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setProject(project);
        return mapToDto(userRepository.save(user));
    }

    @Override
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("User not found");
        }
        userRepository.deleteById(id);
    }

    private UserResponseDto mapToDto(User user) {
        return UserResponseDto.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .userRole(user.getUserRole())
                .projectName(user.getProject() != null ? user.getProject().getName() : null)
                .build();
    }
}
