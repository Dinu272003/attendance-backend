package com.attendance.management.controller;

import com.attendance.management.dto.request.ProjectRequestDto;
import com.attendance.management.dto.response.ApiResponse;
import com.attendance.management.dto.response.ProjectResponseDto;
import com.attendance.management.service.ProjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<ProjectResponseDto>>> getAllProjects() {
        List<ProjectResponseDto> projects = projectService.getAllProjects();
        return ResponseEntity.ok(ApiResponse.success("Projects fetched successfully", projects));
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse<ProjectResponseDto>> addProject(@Valid @RequestBody ProjectRequestDto projectRequestDto) {
        ProjectResponseDto response = projectService.addProject(projectRequestDto);
        return ResponseEntity.ok(ApiResponse.success("Project added successfully", response));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse<ProjectResponseDto>> updateProject(@PathVariable Long id, @Valid @RequestBody ProjectRequestDto projectRequestDto) {
        ProjectResponseDto response = projectService.updateProject(id, projectRequestDto);
        return ResponseEntity.ok(ApiResponse.success("Project updated successfully", response));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse<Object>> deleteProject(@PathVariable Long id) {
        projectService.deleteProject(id);
        return ResponseEntity.ok(ApiResponse.success("Project deleted successfully", null));
    }
}
