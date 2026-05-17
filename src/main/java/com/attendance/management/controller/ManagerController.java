package com.attendance.management.controller;

import com.attendance.management.dto.response.ApiResponse;
import com.attendance.management.dto.response.LeaveResponseDto;
import com.attendance.management.service.LeaveService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/manager")
@RequiredArgsConstructor
public class ManagerController {

    private final LeaveService leaveService;

    @GetMapping("/{managerId}/leaves/pending")
    public ResponseEntity<ApiResponse<List<LeaveResponseDto>>> getPendingLeaves(@PathVariable Long managerId) {
        // managerId is passed but service currently returns all pending leaves
        List<LeaveResponseDto> leaves = leaveService.getPendingLeaves();
        return ResponseEntity.ok(ApiResponse.success("Pending leaves fetched successfully", leaves));
    }

    @PutMapping("/leaves/{leaveId}/approve")
    public ResponseEntity<ApiResponse<LeaveResponseDto>> approveLeave(@PathVariable Long leaveId) {
        LeaveResponseDto response = leaveService.approveLeave(leaveId);
        return ResponseEntity.ok(ApiResponse.success("Leave approved successfully", response));
    }

    @PutMapping("/leaves/{leaveId}/reject")
    public ResponseEntity<ApiResponse<LeaveResponseDto>> rejectLeave(@PathVariable Long leaveId) {
        LeaveResponseDto response = leaveService.rejectLeave(leaveId);
        return ResponseEntity.ok(ApiResponse.success("Leave rejected successfully", response));
    }
}
