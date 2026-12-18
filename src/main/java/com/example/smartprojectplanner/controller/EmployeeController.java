package com.example.smartprojectplanner.controller;

import com.example.smartprojectplanner.model.Assignment;
import com.example.smartprojectplanner.service.AssignmentService;
import com.example.smartprojectplanner.service.TaskService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class EmployeeController {

    private final AssignmentService assignmentService;
    private final TaskService taskService;

    public EmployeeController(AssignmentService assignmentService,
                              TaskService taskService) {
        this.assignmentService = assignmentService;
        this.taskService = taskService;
    }

    // Viser medarbejder- og opgaveoversigten
    @GetMapping("/employees")
    public String showEmployees(Model model) {

        model.addAttribute("employees",
                assignmentService.getAllEmployees());

        model.addAttribute("tasks",
                taskService.findAll());

        model.addAttribute("assignment",
                new Assignment());

        return "employees";
    }
}
