package com.example.smartprojectplanner.service;

import com.example.smartprojectplanner.model.Project;
import com.example.smartprojectplanner.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public void createProject(Project project) {

        if (project.getName() == null || project.getName().isBlank()) {
            throw new IllegalArgumentException("Projektets navn er påkrævet");
        }

        if (project.getStartDate() != null
                && project.getEndDate() != null
                && project.getEndDate().isBefore(project.getStartDate())) {
            throw new IllegalArgumentException(
                    "Slutdatoen må ikke være før startdatoen"
            );
        }

        projectRepository.save(project);
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public void updateProject(Project project) {
        projectRepository.update(project);
    }

    public void deleteProject(int id) {
        projectRepository.deleteById(id);
    }
}