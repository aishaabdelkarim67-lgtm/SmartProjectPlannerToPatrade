package com.example.smartprojectplanner.controller;

import com.example.smartprojectplanner.model.Project;
import com.example.smartprojectplanner.service.ProjectService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ProjectController {

    private final ProjectService projectService;

    // Constructor: Spring injects ProjectService
    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    // US2: Show all projects
    @GetMapping("/projects")
    public String showProjects(
       @RequestParam(required = false) String search,
       Model model){

        List<Project> projects;

        if(search == null || search.isBlank()){

            projects = projectService.getAllProjects();

            }else{
            projects=projectService.searchProjects(search);

            }

            model.addAttribute("projects",projects);
            model.addAttribute("search",search);

        return "projects";
    }

    // US1: Show create project form
    @GetMapping("/projects/create")
    public String showCreateForm(Model model) {
        model.addAttribute("project", new Project());

        return "create-project";
    }

    // US1: Save new project
    @PostMapping("/projects/create")
    public String createProject(@ModelAttribute Project project) {

        projectService.createProject(project);

        return "redirect:/projects";
    }

    // US2: Show project details
    @GetMapping("/projects/{id}")
    public String showProjectDetails(
            @PathVariable int id, Model model) {

        model.addAttribute("project",
                projectService.getProjectById(id));

        return "project-details";
    }

    // Show edit form
    @GetMapping("/projects/{id}/edit")
    public String showEditForm(
            @PathVariable int id, Model model) {

        model.addAttribute("project",
                projectService.getProjectById(id));

        return "edit-project";
    }

    // Save edited project
    @PostMapping("/projects/{id}/edit")
    public String updateProject(
            @PathVariable int id,
            @ModelAttribute Project project) {

        project.setId(id);
        projectService.updateProject(project);

        return "redirect:/projects";
    }

    // Delete project
    @PostMapping("/projects/{id}/delete")
    public String deleteProject(@PathVariable int id) {

        projectService.deleteProject(id);

        return "redirect:/projects";
    }
}


