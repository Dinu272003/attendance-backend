package com.attendance.management.controller;

import com.attendance.management.dto.request.AttendanceRequest;
import com.attendance.management.dto.request.LeaveReviewRequest;
import com.attendance.management.dto.response.AttendanceResponse;
import com.attendance.management.dto.response.LeaveRequestResponse;
import com.attendance.management.dto.response.UserResponse;
import com.attendance.management.service.AttendanceService;
import com.attendance.management.service.LeaveRequestService;
import com.attendance.management.service.UserService;
import com.attendance.management.util.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/manager")
@RequiredArgsConstructor
public class ManagerController {

    private final UserService userService;
    private final AttendanceService attendanceService;
    private final LeaveRequestService leaveRequestService;

    @GetMapping("/{managerId}/team")
    public ResponseEntity<ApiResponse<List<UserResponse>>> getTeam(@PathVariable Long managerId) {
        return ResponseEntity.ok(ApiResponse.success("Team fetched successfully",
                userService.getTeamByManagerId(managerId)));
    }

    @GetMapping("/{managerId}/attendance")
    public ResponseEntity<ApiResponse<List<AttendanceResponse>>> getTeamAttendance(@PathVariable Long managerId) {
        return ResponseEntity.ok(ApiResponse.success("Team attendance fetched",
                attendanceService.getAttendanceByManager(managerId)));
    }

    @PostMapping("/attendance")
    public ResponseEntity<ApiResponse<AttendanceResponse>> markAttendance(
            @Valid @RequestBody AttendanceRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Attendance marked successfully",
                        attendanceService.markAttendance(request)));
    }

    @GetMapping("/{managerId}/leaves/pending")
    public ResponseEntity<ApiResponse<List<LeaveRequestResponse>>> getPendingLeaves(@PathVariable Long managerId) {
        return ResponseEntity.ok(ApiResponse.success("Pending leaves fetched",
                leaveRequestService.getPendingLeavesByManager(managerId)));
    }

    @GetMapping("/{managerId}/leaves")
    public ResponseEntity<ApiResponse<List<LeaveRequestResponse>>> getAllLeaves(@PathVariable Long managerId) {
        return ResponseEntity.ok(ApiResponse.success("Leaves fetched",
                leaveRequestService.getAllLeavesByManager(managerId)));
    }

    @PutMapping("/leaves/{leaveId}/approve")
    public ResponseEntity<ApiResponse<LeaveRequestResponse>> approveLeave(
            @PathVariable Long leaveId, @Valid @RequestBody LeaveReviewRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Leave approved successfully",
                leaveRequestService.approveLeave(leaveId, request)));
    }

    @PutMapping("/leaves/{leaveId}/reject")
    public ResponseEntity<ApiResponse<LeaveRequestResponse>> rejectLeave(
            @PathVariable Long leaveId, @Valid @RequestBody LeaveReviewRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Leave rejected successfully",
                leaveRequestService.rejectLeave(leaveId, request)));
    }
}
