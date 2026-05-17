package com.attendance.management.service;

import com.attendance.management.dto.request.LeaveRequestDto;
import com.attendance.management.dto.response.LeaveResponseDto;
import java.util.List;

public interface LeaveService {
    LeaveResponseDto applyLeave(LeaveRequestDto leaveRequestDto);
    List<LeaveResponseDto> getEmployeeLeaves(Long employeeId);
    List<LeaveResponseDto> getPendingLeaves();
    LeaveResponseDto approveLeave(Long leaveId);
    LeaveResponseDto rejectLeave(Long leaveId);
}
