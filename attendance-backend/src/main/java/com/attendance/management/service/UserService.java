package com.attendance.management.service;

import com.attendance.management.dto.request.UserRequest;
import com.attendance.management.dto.response.UserResponse;
import com.attendance.management.entity.User;
import com.attendance.management.enums.UserRole;

import java.util.List;
import java.util.Optional;

public interface UserService {
    List<UserResponse> getAllUsers();
    List<UserResponse> getUsersByRole(UserRole role);
    UserResponse getUserById(Long id);
    UserResponse createUser(UserRequest request);
    UserResponse updateUser(Long id, UserRequest request);
    void deleteUser(Long id);
    List<UserResponse> getTeamByManagerId(Long managerId);
    Optional<User> findFirstByUserRole(UserRole userRole);
}
