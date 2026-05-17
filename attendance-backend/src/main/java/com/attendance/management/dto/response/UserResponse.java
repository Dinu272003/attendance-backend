package com.attendance.management.dto.response;

import com.attendance.management.enums.UserRole;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponse {
    private Long id;
    private String name;
    private String email;
    private UserRole userRole;
    private Long projectId;
    private String projectName;
    private Long managerId;
    private String managerName;
}
