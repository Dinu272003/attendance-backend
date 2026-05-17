package com.attendance.management.service.impl;

import com.attendance.management.dto.request.UserRequest;
import com.attendance.management.dto.response.UserResponse;
import com.attendance.management.entity.Project;
import com.attendance.management.entity.User;
import com.attendance.management.enums.UserRole;
import com.attendance.management.exception.DuplicateResourceException;
import com.attendance.management.exception.ResourceNotFoundException;
import com.attendance.management.repository.ProjectRepository;
import com.attendance.management.repository.UserRepository;
import com.attendance.management.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final ProjectRepository projectRepository;

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<UserResponse> getUsersByRole(UserRole role) {
        return userRepository.findByUserRole(role).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public UserResponse getUserById(Long id) {
        return mapToResponse(findUserById(id));
    }


    @Override
    public UserResponse createUser(UserRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException(
                    "Email already registered: " + request.getEmail());
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(request.getPassword())
                .userRole(request.getUserRole())
                .build();

        // Project Mapping
        if (request.getProjectId() != null) {

            Project project = projectRepository.findById(request.getProjectId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Project not found"));

            user.setProject(project);
        }

        // AUTO MANAGER ASSIGN
        if (request.getUserRole() == UserRole.EMPLOYEE) {

            User manager = (User) userRepository
                    .findFirstByUserRole(UserRole.MANAGER)
                    .orElseThrow(() ->
                            new ResourceNotFoundException("No manager found"));

            user.setManager(manager);
        }

        return mapToResponse(userRepository.save(user));
    }
    @Override
    public UserResponse updateUser(Long id, UserRequest request) {
        User user = findUserById(id);

        if (!user.getEmail().equals(request.getEmail()) && userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email already in use: " + request.getEmail());
        }

        user.setName(request.getName());
        user.setEmail(request.getEmail());

//        if (request.getPassword() != null && !request.getPassword().isBlank()) {
//            user.setPassword(passwordEncoder.encode(request.getPassword()));
//        }

        if (request.getUserRole() != null) {
            user.setUserRole(request.getUserRole());
        }

        if (request.getProjectId() != null) {
            Project project = projectRepository.findById(request.getProjectId())
                    .orElseThrow(() -> new ResourceNotFoundException("Project not found with id: " + request.getProjectId()));
            user.setProject(project);
        }

        if (request.getManagerId() != null) {
            User manager = findUserById(request.getManagerId());
            user.setManager(manager);
        }

        return mapToResponse(userRepository.save(user));
    }

    @Override
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("User not found with id: " + id);
        }
        userRepository.deleteById(id);
    }

    @Override
    public List<UserResponse> getTeamByManagerId(Long managerId) {
        findUserById(managerId);
        return userRepository.findByManagerId(managerId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<User> findFirstByUserRole(UserRole userRole) {
        return Optional.empty();
    }

    private User findUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }

    private UserResponse mapToResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .userRole(user.getUserRole())
                .projectId(user.getProject() != null ? user.getProject().getId() : null)
                .projectName(user.getProject() != null ? user.getProject().getName() : null)
                .managerId(user.getManager() != null ? user.getManager().getId() : null)
                .managerName(user.getManager() != null ? user.getManager().getName() : null)
                .build();
    }
}
