package com.attendance.management.dto.request;

import com.attendance.management.enums.AttendanceStatus;
import lombok.Data;

@Data
public class AttendanceStatusUpdateDto {
    private AttendanceStatus status;
}
