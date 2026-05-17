package com.attendance.management.controller;

import com.attendance.management.dto.request.UserRequestDto;
import com.attendance.management.dto.response.ApiResponse;
import com.attendance.management.dto.response.UserResponseDto;
import com.attendance.management.service.AdminService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @PostMapping("/create-user")
    public ResponseEntity<ApiResponse<UserResponseDto>> createUser(@Valid @RequestBody UserRequestDto userRequestDto) {
        UserResponseDto response = adminService.createUser(userRequestDto);
        return ResponseEntity.ok(ApiResponse.success("User created successfully", response));
    }

    @GetMapping("/managers/all")
    public ResponseEntity<ApiResponse<List<UserResponseDto>>> getManagers() {
        List<UserResponseDto> managers = adminService.getManagers();
        return ResponseEntity.ok(ApiResponse.success("Managers fetched successfully", managers));
    }

    @GetMapping("/employees/all")
    public ResponseEntity<ApiResponse<List<UserResponseDto>>> getEmployees() {
        List<UserResponseDto> employees = adminService.getEmployees();
        return ResponseEntity.ok(ApiResponse.success("Employees fetched successfully", employees));
    }

    @PutMapping({"/managers/update/{id}", "/employees/update/{id}"})
    public ResponseEntity<ApiResponse<UserResponseDto>> updateUser(@PathVariable Long id, @Valid @RequestBody UserRequestDto userRequestDto) {
        UserResponseDto response = adminService.updateUser(id, userRequestDto);
        return ResponseEntity.ok(ApiResponse.success("User updated successfully", response));
    }

    @DeleteMapping({"/managers/delete/{id}", "/employees/delete/{id}"})
    public ResponseEntity<ApiResponse<Object>> deleteUser(@PathVariable Long id) {
        adminService.deleteUser(id);
        return ResponseEntity.ok(ApiResponse.success("User deleted successfully", null));
    }
}
