
package com.example.smartprojectplanner.controller;

import com.example.smartprojectplanner.model.Employee;
import com.example.smartprojectplanner.model.Project;
import com.example.smartprojectplanner.service.AssignmentService;
import com.example.smartprojectplanner.service.PlanningService;
import com.example.smartprojectplanner.service.ProjectService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class DashboardController {

    private final PlanningService planningService;
    private final AssignmentService assignmentService;
    private final ProjectService projectService;

    public DashboardController(
            PlanningService planningService,
            AssignmentService assignmentService,
            ProjectService projectService) {

        this.planningService = planningService;
        this.assignmentService = assignmentService;
        this.projectService = projectService;
    }

    @GetMapping("/dashboard")
    public String showDashboard(Model model) {

        List<Project> projects = projectService.getAllProjects();
        List<Project> upcomingProjects = projectService.getUpcomingProjects();

        double totalEstimatedHours = 0;

        for (Project project : projects) {
            if (project.getEstimatedHours() != null) {
                totalEstimatedHours += project.getEstimatedHours();
            }
        }

        LocalDate today = LocalDate.now();
        LocalDate weekStart = today.with(
                TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)
        );

        List<Employee> employees = assignmentService.getAllEmployees();

        int overloadedEmployeeCount = 0;

        for (Employee employee : employees) {
            if (planningService.isOverloaded(employee.getId(), weekStart)) {
                overloadedEmployeeCount++;
            }
        }

        model.addAttribute("projectCount", projects.size());
        model.addAttribute("totalEstimatedHours", totalEstimatedHours);
        model.addAttribute("deadlineCount", upcomingProjects.size());
        model.addAttribute("overloadedEmployeeCount", overloadedEmployeeCount);
        model.addAttribute("upcomingProjects", upcomingProjects);

        return "dashboard";
    }

    @GetMapping("/planning")
    public String showPlanning(
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date,
            Model model) {

        if (date == null) {
            date = LocalDate.now();
        }

        LocalDate weekStart = date.with(
                TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)
        );

        List<Employee> employees = assignmentService.getAllEmployees();

        Map<Integer, Double> loads = new HashMap<>();
        Map<Integer, Boolean> overloaded = new HashMap<>();

        for (Employee employee : employees) {
            loads.put(
                    employee.getId(),
                    planningService.calculateEmployeeLoad(employee.getId(), weekStart)
            );

            overloaded.put(
                    employee.getId(),
                    planningService.isOverloaded(employee.getId(), weekStart)
            );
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
