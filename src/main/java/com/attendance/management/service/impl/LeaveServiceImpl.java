package com.attendance.management.service.impl;

import com.attendance.management.dto.request.LeaveRequestDto;
import com.attendance.management.dto.response.LeaveResponseDto;
import com.attendance.management.entity.Leave;
import com.attendance.management.entity.User;
import com.attendance.management.enums.LeaveStatus;
import com.attendance.management.exception.ResourceNotFoundException;
import com.attendance.management.repository.LeaveRepository;
import com.attendance.management.repository.UserRepository;
import com.attendance.management.service.LeaveService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LeaveServiceImpl implements LeaveService {

    private final LeaveRepository leaveRepository;
    private final UserRepository userRepository;

    @Override
    public LeaveResponseDto applyLeave(LeaveRequestDto dto) {
        User employee = userRepository.findById(dto.getEmployeeId())
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        Leave leave = Leave.builder()
                .employee(employee)
                .reason(dto.getReason())
                .startDate(dto.getStartDate())
                .endDate(dto.getEndDate())
                .status(LeaveStatus.PENDING)
                .build();
        return mapToDto(leaveRepository.save(leave));
    }

    @Override
    public List<LeaveResponseDto> getEmployeeLeaves(Long employeeId) {
        return leaveRepository.findAllByEmployeeId(employeeId).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<LeaveResponseDto> getPendingLeaves() {
        return leaveRepository.findAllByStatus(LeaveStatus.PENDING).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public LeaveResponseDto approveLeave(Long leaveId) {
        Leave leave = leaveRepository.findById(leaveId)
                .orElseThrow(() -> new ResourceNotFoundException("Leave request not found"));
        leave.setStatus(LeaveStatus.APPROVED);
        return mapToDto(leaveRepository.save(leave));
    }

    @Override
    public LeaveResponseDto rejectLeave(Long leaveId) {
        Leave leave = leaveRepository.findById(leaveId)
                .orElseThrow(() -> new ResourceNotFoundException("Leave request not found"));
        leave.setStatus(LeaveStatus.REJECTED);
        return mapToDto(leaveRepository.save(leave));
    }

    private LeaveResponseDto mapToDto(Leave leave) {
        return LeaveResponseDto.builder()
                .id(leave.getId())
                .employeeName(leave.getEmployee().getName())
                .reason(leave.getReason())
                .startDate(leave.getStartDate())
                .endDate(leave.getEndDate())
                .status(leave.getStatus())
                .build();
    }
}
