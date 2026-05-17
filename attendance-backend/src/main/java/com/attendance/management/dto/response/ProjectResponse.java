package com.attendance.management.dto.response;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDate;

@Data
@Builder
public class ProjectResponse {
    private Long id;
    private String name;
    private String description;
    private Integer duration;
    private LocalDate startDate;
    private int memberCount;
}
