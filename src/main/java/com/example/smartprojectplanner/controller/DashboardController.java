package com.example.smartprojectplanner.controller;

import com.example.smartprojectplanner.model.Project;
import com.example.smartprojectplanner.service.ProjectService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class DashboardController {

    private final ProjectService projectService;

    public DashboardController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping("/dashboard")
    public String showDashboard(Model model) {

        List<Project> upcomingProjects =
                projectService.getUpcomingProjects();

        model.addAttribute("projectCount",
                projectService.getAllProjects().size());

        model.addAttribute("upcomingProjects",
                upcomingProjects);

        model.addAttribute("deadlineCount",
                upcomingProjects.size());

        return "dashboard";
    }
}