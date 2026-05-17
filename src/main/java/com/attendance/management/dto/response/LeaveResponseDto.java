package com.attendance.management.dto.response;

import com.attendance.management.enums.LeaveStatus;
import lombok.Builder;
import lombok.Data;
import java.time.LocalDate;

@Data
@Builder
public class LeaveResponseDto {
    private Long id;
    private String employeeName;
    private String reason;
    private LocalDate startDate;
    private LocalDate endDate;
    private LeaveStatus status;
}
