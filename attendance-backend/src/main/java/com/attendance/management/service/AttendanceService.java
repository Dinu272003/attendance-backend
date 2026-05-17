package com.attendance.management.service;

import com.attendance.management.dto.request.AttendanceRequest;
import com.attendance.management.dto.response.AttendanceResponse;
import com.attendance.management.dto.response.AttendanceStatsResponse;

import java.util.List;

public interface AttendanceService {
    List<AttendanceResponse> getAllAttendance();
    List<AttendanceResponse> getAttendanceByEmployee(Long employeeId);
    List<AttendanceResponse> getAttendanceByManager(Long managerId);
    AttendanceResponse markAttendance(AttendanceRequest request);
    AttendanceResponse updateAttendance(Long id, AttendanceRequest request);
    void deleteAttendance(Long id);
    List<AttendanceStatsResponse> getAttendanceStats();
}
