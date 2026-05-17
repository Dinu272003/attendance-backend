package com.attendance.management.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AttendanceStatsResponse {
    private Long employeeId;
    private String employeeName;
    private String projectName;
    private long totalPresent;
    private long totalAbsent;
    private long totalLeave;
    private long totalRecords;
}
