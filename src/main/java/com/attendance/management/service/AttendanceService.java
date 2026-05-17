package com.attendance.management.service;

import com.attendance.management.dto.request.AttendanceRequestDto;
import com.attendance.management.dto.response.AttendanceResponseDto;
import java.util.List;

public interface AttendanceService {
    List<AttendanceResponseDto> getAllAttendance();
    AttendanceResponseDto addAttendance(AttendanceRequestDto attendanceRequestDto);
    AttendanceResponseDto updateAttendance(Long id, AttendanceStatusUpdateDto updateDto);
    void deleteAttendance(Long id);
}
