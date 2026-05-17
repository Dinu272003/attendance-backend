package com.attendance.management.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LeaveReviewRequest {

    @NotNull(message = "Manager ID is required")
    private Long managerId;
}
