package com.attendance.management.service;

import com.attendance.management.dto.request.ProjectRequestDto;
import com.attendance.management.dto.response.ProjectResponseDto;
import java.util.List;

public interface ProjectService {
    List<ProjectResponseDto> getAllProjects();
    ProjectResponseDto addProject(ProjectRequestDto projectRequestDto);
    ProjectResponseDto updateProject(Long id, ProjectRequestDto projectRequestDto);
    void deleteProject(Long id);
}
