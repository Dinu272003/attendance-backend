package com.attendance.management.dto.response;

import com.attendance.management.enums.AttendanceStatus;
import lombok.Builder;
import lombok.Data;
import java.time.LocalDate;

@Data
@Builder
public class AttendanceResponse {
    private Long id;
    private LocalDate date;
    private AttendanceStatus status;
    private Long employeeId;
    private String employeeName;
    private Long projectId;
    private String projectName;
    private String markedByName;
}
