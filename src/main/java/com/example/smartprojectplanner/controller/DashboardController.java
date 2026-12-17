package com.example.smartprojectplanner.controller;

import com.example.smartprojectplanner.model.Employee;
import com.example.smartprojectplanner.service.AssignmentService;
import com.example.smartprojectplanner.service.PlanningService;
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

    public DashboardController(PlanningService planningService, AssignmentService assignmentService) {
        this.planningService = planningService;
        this.assignmentService = assignmentService;
    }

    // Dette er til US10, hvor brugeren åbner siden 'Planlægning' og vælger en uge
    @GetMapping("/planning")
    public String showDashboard(@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
                                Model model) {
        // Hvis ingen dag er valgt, bruges dags dato
        if (date == null) {
            date = LocalDate.now();
        }

        // Ugen starter om mandagen
        LocalDate weekStart = date.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));

        List<Employee> employees = assignmentService.getAllEmployees();
        Map<Integer, Double> loads = new HashMap<>();
        Map<Integer, Boolean> overloaded = new HashMap<>();

        for (Employee employee : employees) {
            loads.put(employee.getId(), planningService.calculateEmployeeLoad(employee.getId(), weekStart));
            overloaded.put(employee.getId(), planningService.isOverloaded(employee.getId(), weekStart));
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