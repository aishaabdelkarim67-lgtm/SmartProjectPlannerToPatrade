package com.example.smartprojectplanner.controller;

import com.example.smartprojectplanner.model.Project;
import com.example.smartprojectplanner.service.ProjectService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

    @Controller
    public class ProjectController {

        private final ProjectService projectService;

        // Constructor: Spring injects ProjectService
        public ProjectController(ProjectService projectService) {
            this.projectService = projectService;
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

        // US2: Show and search projects
        @GetMapping("/projects")
        public String showProjects(@RequestParam(required = false) String search,
                                   Model model) {

            if (search == null || search.isEmpty()) {
                model.addAttribute("projects",
                        projectService.getAllProjects());
            } else {
                model.addAttribute("projects",
                        projectService.searchProjects(search));
            }

            model.addAttribute("search", search);

            return "projects";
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


