package com.attendance.management.service.impl;

import com.attendance.management.dto.request.LeaveRequestDto;
import com.attendance.management.dto.request.LeaveReviewRequest;
import com.attendance.management.dto.response.LeaveRequestResponse;
import com.attendance.management.entity.LeaveRequest;
import com.attendance.management.entity.User;
import com.attendance.management.enums.LeaveStatus;
import com.attendance.management.exception.ResourceNotFoundException;
import com.attendance.management.repository.LeaveRequestRepository;
import com.attendance.management.repository.UserRepository;
import com.attendance.management.service.LeaveRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LeaveRequestServiceImpl implements LeaveRequestService {

    private final LeaveRequestRepository leaveRequestRepository;
    private final UserRepository userRepository;

    @Override
    public LeaveRequestResponse applyLeave(LeaveRequestDto request) {
        User user = findUserById(request.getUserId());

        LeaveRequest leave = LeaveRequest.builder()
                .user(user)
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .reason(request.getReason())
                .status(LeaveStatus.PENDING)
                .build();

        return mapToResponse(leaveRequestRepository.save(leave));
    }

    @Override
    public List<LeaveRequestResponse> getLeavesByEmployee(Long employeeId) {
        return leaveRequestRepository.findByUserId(employeeId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<LeaveRequestResponse> getPendingLeavesByManager(Long managerId) {
        return leaveRequestRepository.findByManagerIdAndStatus(managerId, LeaveStatus.PENDING).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<LeaveRequestResponse> getAllLeavesByManager(Long managerId) {
        return leaveRequestRepository.findByManagerId(managerId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public LeaveRequestResponse approveLeave(Long leaveId, LeaveReviewRequest request) {
        LeaveRequest leave = findLeaveById(leaveId);
        User manager = findUserById(request.getManagerId());
        leave.setStatus(LeaveStatus.APPROVED);
        leave.setReviewedBy(manager);
        return mapToResponse(leaveRequestRepository.save(leave));
    }

    @Override
    public LeaveRequestResponse rejectLeave(Long leaveId, LeaveReviewRequest request) {
        LeaveRequest leave = findLeaveById(leaveId);
        User manager = findUserById(request.getManagerId());
        leave.setStatus(LeaveStatus.REJECTED);
        leave.setReviewedBy(manager);
        return mapToResponse(leaveRequestRepository.save(leave));
    }

    private LeaveRequest findLeaveById(Long id) {
        return leaveRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Leave request not found with id: " + id));
    }

    private User findUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }

    private LeaveRequestResponse mapToResponse(LeaveRequest leave) {
        return LeaveRequestResponse.builder()
                .id(leave.getId())
                .userId(leave.getUser().getId())
                .userName(leave.getUser().getName())
                .startDate(leave.getStartDate())
                .endDate(leave.getEndDate())
                .reason(leave.getReason())
                .status(leave.getStatus())
                .reviewedByName(leave.getReviewedBy() != null ? leave.getReviewedBy().getName() : null)
                .build();
    }
}
