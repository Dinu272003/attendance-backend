package com.attendance.management.controller;

import com.attendance.management.dto.request.AttendanceRequest;
import com.attendance.management.dto.response.AttendanceResponse;
import com.attendance.management.dto.response.AttendanceStatsResponse;
import com.attendance.management.service.AttendanceService;
import com.attendance.management.util.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService attendanceService;

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<AttendanceResponse>>> getAllAttendance() {
        return ResponseEntity.ok(ApiResponse.success("Attendance fetched successfully",
                attendanceService.getAllAttendance()));
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<ApiResponse<List<AttendanceResponse>>> getByEmployee(@PathVariable Long employeeId) {
        return ResponseEntity.ok(ApiResponse.success("Employee attendance fetched",
                attendanceService.getAttendanceByEmployee(employeeId)));
    }

    @GetMapping("/manager/{managerId}")
    public ResponseEntity<ApiResponse<List<AttendanceResponse>>> getByManager(@PathVariable Long managerId) {
        return ResponseEntity.ok(ApiResponse.success("Team attendance fetched",
                attendanceService.getAttendanceByManager(managerId)));
    }

    @GetMapping("/stats")
    public ResponseEntity<ApiResponse<List<AttendanceStatsResponse>>> getStats() {
        return ResponseEntity.ok(ApiResponse.success("Attendance stats fetched",
                attendanceService.getAttendanceStats()));
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse<AttendanceResponse>> markAttendance(
            @Valid @RequestBody AttendanceRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Attendance marked successfully",
                        attendanceService.markAttendance(request)));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse<AttendanceResponse>> updateAttendance(
            @PathVariable Long id, @Valid @RequestBody AttendanceRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Attendance updated successfully",
                attendanceService.updateAttendance(id, request)));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteAttendance(@PathVariable Long id) {
        attendanceService.deleteAttendance(id);
        return ResponseEntity.ok(ApiResponse.success("Attendance deleted successfully"));
    }
}
