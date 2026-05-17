package com.attendance.management.service.impl;

import com.attendance.management.dto.request.ProjectRequestDto;
import com.attendance.management.dto.response.ProjectResponseDto;
import com.attendance.management.entity.Project;
import com.attendance.management.exception.ResourceNotFoundException;
import com.attendance.management.repository.ProjectRepository;
import com.attendance.management.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;

    @Override
    public List<ProjectResponseDto> getAllProjects() {
        return projectRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProjectResponseDto addProject(ProjectRequestDto dto) {
        Project project = Project.builder()
                .name(dto.getName())
                .duration(dto.getDuration())
                .startDate(dto.getStartDate())
                .build();
        return mapToDto(projectRepository.save(project));
    }

    @Override
    public ProjectResponseDto updateProject(Long id, ProjectRequestDto dto) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));
        project.setName(dto.getName());
        project.setDuration(dto.getDuration());
        project.setStartDate(dto.getStartDate());
        return mapToDto(projectRepository.save(project));
    }

    @Override
    public void deleteProject(Long id) {
        if (!projectRepository.existsById(id)) {
            throw new ResourceNotFoundException("Project not found");
        }
        projectRepository.deleteById(id);
    }

    private ProjectResponseDto mapToDto(Project project) {
        return ProjectResponseDto.builder()
                .id(project.getId())
                .name(project.getName())
                .duration(project.getDuration())
                .startDate(project.getStartDate())
                .build();
    }
}
