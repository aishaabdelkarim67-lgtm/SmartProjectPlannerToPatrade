

package com.example.smartprojectplanner.service;

import com.example.smartprojectplanner.model.Project;
import com.example.smartprojectplanner.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.time.LocalDate;
import java.util.List;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    // US1: Create project
    public void createProject(Project project) {

        if (project.getName() == null || project.getName().isBlank()) {
            throw new IllegalArgumentException(
                    "Projektets navn er påkrævet"
            );
        }

        if (project.getStartDate() != null
                && project.getDeadline() != null
                && project.getDeadline().isBefore(project.getStartDate())) {

            throw new IllegalArgumentException(
                    "Deadline må ikke være før startdatoen"
            );
        }

        projectRepository.save(project);
    }

    // US2: Get all projects
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    // US2: Search projects by name
    public List<Project> searchProjects(String name) {
        return projectRepository.searchByName(name);
    }

    // Get one project by ID
    public Project getProjectById(int id) {
        return projectRepository.findById(id);
    }

    // Update project
    public void updateProject(Project project) {
        projectRepository.update(project);
    }

    // Delete project
    public void deleteProject(int id) {
        projectRepository.deleteById(id);
    }

    // Dashboard: Get upcoming projects
    public List<Project> getUpcomingProjects() {
        List<Project> upcomingProjects = new ArrayList<>();

        for (Project project : projectRepository.findAll()) {
            if (project.getDeadline() != null
                    && !project.getDeadline().isBefore(LocalDate.now())) {
                upcomingProjects.add(project);
            }
        }

        return upcomingProjects;
    }
}
