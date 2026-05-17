package com.attendance.management.service.impl;

import com.attendance.management.dto.request.AttendanceRequest;
import com.attendance.management.dto.response.AttendanceResponse;
import com.attendance.management.dto.response.AttendanceStatsResponse;
import com.attendance.management.entity.Attendance;
import com.attendance.management.entity.User;
import com.attendance.management.enums.AttendanceStatus;
import com.attendance.management.enums.UserRole;
import com.attendance.management.exception.DuplicateResourceException;
import com.attendance.management.exception.ResourceNotFoundException;
import com.attendance.management.repository.AttendanceRepository;
import com.attendance.management.repository.UserRepository;
import com.attendance.management.service.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final UserRepository userRepository;

    @Override
    public List<AttendanceResponse> getAllAttendance() {
        return attendanceRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<AttendanceResponse> getAttendanceByEmployee(Long employeeId) {
        return attendanceRepository.findByEmployeeId(employeeId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<AttendanceResponse> getAttendanceByManager(Long managerId) {
        return attendanceRepository.findByMarkedById(managerId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public AttendanceResponse markAttendance(AttendanceRequest request) {
        if (attendanceRepository.existsByEmployeeIdAndDate(request.getEmployeeId(), request.getDate())) {
            throw new DuplicateResourceException(
                    "Attendance already marked for employee " + request.getEmployeeId() + " on " + request.getDate());
        }

        User employee = findUserById(request.getEmployeeId());
        User manager = findUserById(request.getManagerId());

        Attendance attendance = Attendance.builder()
                .employee(employee)
                .markedBy(manager)
                .date(request.getDate())
                .status(request.getStatus())
                .project(employee.getProject())
                .build();

        return mapToResponse(attendanceRepository.save(attendance));
    }

    @Override
    public AttendanceResponse updateAttendance(Long id, AttendanceRequest request) {
        Attendance attendance = attendanceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Attendance record not found with id: " + id));

        attendance.setDate(request.getDate());
        attendance.setStatus(request.getStatus());

        return mapToResponse(attendanceRepository.save(attendance));
    }

    @Override
    public void deleteAttendance(Long id) {
        if (!attendanceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Attendance record not found with id: " + id);
        }
        attendanceRepository.deleteById(id);
    }

    @Override
    public List<AttendanceStatsResponse> getAttendanceStats() {
        return userRepository.findByUserRole(UserRole.EMPLOYEE).stream()
                .map(employee -> AttendanceStatsResponse.builder()
                        .employeeId(employee.getId())
                        .employeeName(employee.getName())
                        .projectName(employee.getProject() != null ? employee.getProject().getName() : "N/A")
                        .totalPresent(attendanceRepository.countByEmployeeIdAndStatus(employee.getId(), AttendanceStatus.PRESENT))
                        .totalAbsent(attendanceRepository.countByEmployeeIdAndStatus(employee.getId(), AttendanceStatus.ABSENT))
                        .totalLeave(attendanceRepository.countByEmployeeIdAndStatus(employee.getId(), AttendanceStatus.LEAVE))
                        .totalRecords(attendanceRepository.findByEmployeeId(employee.getId()).size())
                        .build())
                .collect(Collectors.toList());
    }

    private User findUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }

    private AttendanceResponse mapToResponse(Attendance a) {
        return AttendanceResponse.builder()
                .id(a.getId())
                .date(a.getDate())
                .status(a.getStatus())
                .employeeId(a.getEmployee().getId())
                .employeeName(a.getEmployee().getName())
                .projectId(a.getProject() != null ? a.getProject().getId() : null)
                .projectName(a.getProject() != null ? a.getProject().getName() : null)
                .markedByName(a.getMarkedBy() != null ? a.getMarkedBy().getName() : null)
                .build();
    }
}
