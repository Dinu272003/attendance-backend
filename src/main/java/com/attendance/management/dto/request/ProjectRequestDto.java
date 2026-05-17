package com.attendance.management.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.time.LocalDate;

@Data
public class ProjectRequestDto {
    @NotBlank(message = "Project name is required")
    private String name;
    
    @NotBlank(message = "Duration is required")
    private String duration;
    
    private LocalDate startDate;
}
