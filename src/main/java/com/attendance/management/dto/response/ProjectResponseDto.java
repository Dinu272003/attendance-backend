package com.attendance.management.dto.response;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDate;

@Data
@Builder
public class ProjectResponseDto {
    private Long id;
    private String name;
    private String duration;
    private LocalDate startDate;
}
