package com.example.smartprojectplanner.controller;

import com.example.smartprojectplanner.model.SubProject;
import com.example.smartprojectplanner.service.SubProjectService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class SubProjectController {

    private final SubProjectService subProjectService;

    // Constructor: Spring injects ProjectService
    public SubProjectController(SubProjectService subProjectService) {
        this.subProjectService = subProjectService;
    }

    // US2: Show all projects
    @GetMapping("/projects/{projectId}/subprojects")
    public String showSubProjects(
            @PathVariable int projectId,
            Model model) {
        model.addAttribute("projectId",projectId);

        model.addAttribute(
                "subprojects",
                subProjectService.getSubProjectsByProjectId(
                        projectId
                )
        );

        return "subprojects";

    }

    // US1: Show create project form
    @GetMapping("/projects/{projectId}/subprojects/create")
    public String showCreateForm(
            @PathVariable int projectId,
            Model model){

        SubProject subProject = new SubProject();

        subProject.setProjectId(projectId);

        model.addAttribute("subProject", subProject);

        model.addAttribute("projectId", projectId);

        return "create-subproject";

    }


    @PostMapping("/projects/{projectId}/subprojects/create")
    public String createSubProject(
            @PathVariable int projectId,
            @ModelAttribute SubProject subProject){

        subProject.setProjectId(projectId);

        subProjectService.createSubProject(subProject);

        return "redirect:/projects/" + projectId + "/subprojects";
    }
}













