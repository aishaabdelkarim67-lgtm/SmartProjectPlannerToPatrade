package com.example.smartprojectplanner.controller;

import com.example.smartprojectplanner.model.*;
import com.example.smartprojectplanner.repository.TaskRepository;
import com.example.smartprojectplanner.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.DayOfWeek;
import java.time.temporal.TemporalAdjusters;
import java.util.*;

@Controller
public class DashboardController {

    private final ProjectService projectService;
    private final TaskRepository taskRepository;
    private final PlanningService planningService;
    private final AssignmentService assignmentService;

    public DashboardController(ProjectService projectService,
                               TaskRepository taskRepository,
                               PlanningService planningService,
                               AssignmentService assignmentService) {
        this.projectService = projectService;
        this.taskRepository = taskRepository;
        this.planningService = planningService;
        this.assignmentService = assignmentService;
    }

    // Dashboard
    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        List<Project> projects = projectService.getAllProjects();
        List<Task> tasks = taskRepository.findAll();

        double totalEstimatedHours = 0;

        for (Task task : tasks) {
            totalEstimatedHours += task.getEstimatedHours();
        }

        List<Project> upcomingProjects =
                projectService.getUpcomingProjects();

        int overloadedEmployeeCount = 0;

        LocalDate weekStart = LocalDate.now()
                .with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));

        for (Employee employee : assignmentService.getAllEmployees()) {
            if (planningService.isOverloaded(employee.getId(), weekStart)) {
                overloadedEmployeeCount++;
            }
        }

        model.addAttribute("projectCount", projects.size());
        model.addAttribute("totalEstimatedHours", totalEstimatedHours);
        model.addAttribute("deadlineCount", upcomingProjects.size());
        model.addAttribute("upcomingProjects", upcomingProjects);
        model.addAttribute("overloadedEmployeeCount", overloadedEmployeeCount);

        return "dashboard";
    }

    // US10 - Planlægning
    @GetMapping("/planning")
    public String planning(
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date,
            Model model) {

        if (date == null) {
            date = LocalDate.now();
        }

        LocalDate weekStart = date.with(
                TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));

        List<Employee> employees = assignmentService.getAllEmployees();

        Map<Integer, Double> loads = new HashMap<>();
        Map<Integer, Boolean> overloaded = new HashMap<>();

        for (Employee employee : employees) {
            loads.put(employee.getId(),
                    planningService.calculateEmployeeLoad(
                            employee.getId(), weekStart));

            overloaded.put(employee.getId(),
                    planningService.isOverloaded(
                            employee.getId(), weekStart));
        }

        model.addAttribute("date", date);
        model.addAttribute("weekStart", weekStart);
        model.addAttribute("weekEnd", weekStart.plusDays(6));
        model.addAttribute("employees", employees);
        model.addAttribute("loads", loads);
        model.addAttribute("overloaded", overloaded);

        return "planning";
    }
}
