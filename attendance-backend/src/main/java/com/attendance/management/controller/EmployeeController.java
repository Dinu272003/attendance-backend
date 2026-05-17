package com.attendance.management.controller;

import com.attendance.management.dto.request.LeaveRequestDto;
import com.attendance.management.dto.response.AttendanceResponse;
import com.attendance.management.dto.response.LeaveRequestResponse;
import com.attendance.management.service.AttendanceService;
import com.attendance.management.service.LeaveRequestService;
import com.attendance.management.util.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee")
@RequiredArgsConstructor
public class EmployeeController {

    private final AttendanceService attendanceService;
    private final LeaveRequestService leaveRequestService;

    @GetMapping("/{employeeId}/attendance")
    public ResponseEntity<ApiResponse<List<AttendanceResponse>>> getMyAttendance(@PathVariable Long employeeId) {
        return ResponseEntity.ok(ApiResponse.success("Attendance fetched successfully",
                attendanceService.getAttendanceByEmployee(employeeId)));
    }

    @GetMapping("/{employeeId}/leaves")
    public ResponseEntity<ApiResponse<List<LeaveRequestResponse>>> getMyLeaves(@PathVariable Long employeeId) {
        return ResponseEntity.ok(ApiResponse.success("Leave requests fetched successfully",
                leaveRequestService.getLeavesByEmployee(employeeId)));
    }

    @PostMapping("/leave")
    public ResponseEntity<ApiResponse<LeaveRequestResponse>> applyLeave(
            @Valid @RequestBody LeaveRequestDto request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Leave applied successfully",
                        leaveRequestService.applyLeave(request)));
    }
}
