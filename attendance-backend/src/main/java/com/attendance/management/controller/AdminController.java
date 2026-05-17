package com.attendance.management.controller;

import com.attendance.management.dto.request.UserRequest;
import com.attendance.management.dto.response.UserResponse;
import com.attendance.management.enums.UserRole;
import com.attendance.management.service.UserService;
import com.attendance.management.util.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UserService userService;

    @GetMapping("/users")
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllUsers(
            @RequestParam(required = false) UserRole role) {
        List<UserResponse> users = (role != null)
                ? userService.getUsersByRole(role)
                : userService.getAllUsers();
        return ResponseEntity.ok(ApiResponse.success("Users fetched successfully", users));
    }

    @GetMapping("/managers/all")
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllManagers() {
        return ResponseEntity.ok(ApiResponse.success("Managers fetched successfully",
                userService.getUsersByRole(UserRole.MANAGER)));
    }

    @GetMapping("/employees/all")
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllEmployees() {
        return ResponseEntity.ok(ApiResponse.success("Employees fetched successfully",
                userService.getUsersByRole(UserRole.EMPLOYEE)));
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success("User fetched successfully", userService.getUserById(id)));
    }

    @PostMapping("/create-user")
    public ResponseEntity<ApiResponse<UserResponse>> createUser(@Valid @RequestBody UserRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("User created successfully", userService.createUser(request)));
    }

    @PutMapping("/managers/update/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> updateManager(
            @PathVariable Long id, @Valid @RequestBody UserRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Manager updated successfully", userService.updateUser(id, request)));
    }

    @PutMapping("/employees/update/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> updateEmployee(
            @PathVariable Long id, @Valid @RequestBody UserRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Employee updated successfully", userService.updateUser(id, request)));
    }

    @DeleteMapping("/managers/delete/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteManager(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok(ApiResponse.success("Manager deleted successfully"));
    }

    @DeleteMapping("/employees/delete/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteEmployee(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok(ApiResponse.success("Employee deleted successfully"));
    }
}
