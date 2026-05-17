package com.attendance.management.controller;

import com.attendance.management.dto.request.LeaveRequestDto;
import com.attendance.management.dto.response.ApiResponse;
import com.attendance.management.dto.response.LeaveResponseDto;
import com.attendance.management.service.LeaveService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
@RequiredArgsConstructor
public class EmployeeController {

    private final LeaveService leaveService;

    @PostMapping("/leave")
    public ResponseEntity<ApiResponse<LeaveResponseDto>> applyLeave(@Valid @RequestBody LeaveRequestDto dto) {
        LeaveResponseDto response = leaveService.applyLeave(dto);
        return ResponseEntity.ok(ApiResponse.success("Leave request submitted successfully", response));
    }

    @GetMapping("/{employeeId}/leaves")
    public ResponseEntity<ApiResponse<List<LeaveResponseDto>>> getEmployeeLeaves(@PathVariable Long employeeId) {
        List<LeaveResponseDto> leaves = leaveService.getEmployeeLeaves(employeeId);
        return ResponseEntity.ok(ApiResponse.success("Leaves fetched successfully", leaves));
    }
}
