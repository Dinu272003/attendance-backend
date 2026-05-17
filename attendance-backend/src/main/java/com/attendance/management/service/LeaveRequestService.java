package com.attendance.management.service;

import com.attendance.management.dto.request.LeaveRequestDto;
import com.attendance.management.dto.request.LeaveReviewRequest;
import com.attendance.management.dto.response.LeaveRequestResponse;

import java.util.List;

public interface LeaveRequestService {
    LeaveRequestResponse applyLeave(LeaveRequestDto request);
    List<LeaveRequestResponse> getLeavesByEmployee(Long employeeId);
    List<LeaveRequestResponse> getPendingLeavesByManager(Long managerId);
    List<LeaveRequestResponse> getAllLeavesByManager(Long managerId);
    LeaveRequestResponse approveLeave(Long leaveId, LeaveReviewRequest request);
    LeaveRequestResponse rejectLeave(Long leaveId, LeaveReviewRequest request);
}
