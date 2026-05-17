package com.attendance.management.controller;

import com.attendance.management.dto.request.AttendanceRequestDto;
import com.attendance.management.dto.request.AttendanceStatusUpdateDto;
import com.attendance.management.dto.response.ApiResponse;
import com.attendance.management.dto.response.AttendanceResponseDto;
import com.attendance.management.service.AttendanceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/attendance")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService attendanceService;

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<AttendanceResponseDto>>> getAllAttendance() {
        List<AttendanceResponseDto> attendance = attendanceService.getAllAttendance();
        return ResponseEntity.ok(ApiResponse.success("Attendance fetched successfully", attendance));
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse<AttendanceResponseDto>> addAttendance(@Valid @RequestBody AttendanceRequestDto dto) {
        AttendanceResponseDto response = attendanceService.addAttendance(dto);
        return ResponseEntity.ok(ApiResponse.success("Attendance marked successfully", response));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse<AttendanceResponseDto>> updateAttendance(@PathVariable Long id, @Valid @RequestBody AttendanceStatusUpdateDto dto) {
        AttendanceResponseDto response = attendanceService.updateAttendance(id, dto);
        return ResponseEntity.ok(ApiResponse.success("Attendance updated successfully", response));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse<Object>> deleteAttendance(@PathVariable Long id) {
        attendanceService.deleteAttendance(id);
        return ResponseEntity.ok(ApiResponse.success("Attendance deleted successfully", null));
    }
}
