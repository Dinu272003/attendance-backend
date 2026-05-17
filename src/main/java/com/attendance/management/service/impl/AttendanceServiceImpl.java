package com.attendance.management.service.impl;

import com.attendance.management.dto.request.AttendanceRequestDto;
import com.attendance.management.dto.request.AttendanceStatusUpdateDto;
import com.attendance.management.dto.response.AttendanceResponseDto;
import com.attendance.management.entity.Attendance;
import com.attendance.management.entity.Project;
import com.attendance.management.entity.User;
import com.attendance.management.exception.ResourceNotFoundException;
import com.attendance.management.repository.AttendanceRepository;
import com.attendance.management.repository.ProjectRepository;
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
    private final ProjectRepository projectRepository;

    @Override
    public List<AttendanceResponseDto> getAllAttendance() {
        return attendanceRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public AttendanceResponseDto addAttendance(AttendanceRequestDto dto) {
        User employee = userRepository.findById(dto.getEmployeeId())
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
        Project project = projectRepository.findById(dto.getProjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));

        Attendance attendance = Attendance.builder()
                .employee(employee)
                .project(project)
                .date(dto.getDate())
                .status(dto.getStatus())
                .build();
        return mapToDto(attendanceRepository.save(attendance));
    }

    @Override
    public AttendanceResponseDto updateAttendance(Long id, AttendanceStatusUpdateDto dto) {
        Attendance attendance = attendanceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Attendance record not found"));
        attendance.setStatus(dto.getStatus());
        return mapToDto(attendanceRepository.save(attendance));
    }

    @Override
    public void deleteAttendance(Long id) {
        if (!attendanceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Attendance record not found");
        }
        attendanceRepository.deleteById(id);
    }

    private AttendanceResponseDto mapToDto(Attendance attendance) {
        return AttendanceResponseDto.builder()
                .id(attendance.getId())
                .employeeName(attendance.getEmployee().getName())
                .projectName(attendance.getProject().getName())
                .date(attendance.getDate())
                .status(attendance.getStatus())
                .build();
    }
}
