package com.example.smartprojectplanner.service;

import com.example.smartprojectplanner.model.Assignment;
import com.example.smartprojectplanner.model.Employee;
import com.example.smartprojectplanner.model.Task;
import com.example.smartprojectplanner.repository.AssignmentRepository;
import com.example.smartprojectplanner.repository.EmployeeRepository;
import com.example.smartprojectplanner.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class PlanningService {

    private final EmployeeRepository employeeRepository;
    private final AssignmentRepository assignmentRepository;
    private final TaskRepository taskRepository;

    public PlanningService(EmployeeRepository employeeRepository, AssignmentRepository assignmentRepository,
                           TaskRepository taskRepository) {
        this.employeeRepository = employeeRepository;
        this.assignmentRepository = assignmentRepository;
        this.taskRepository = taskRepository;
    }

    // Dette er til US10, som beregner medarbejderens samlede tildelte timer for den valgte uge
    public double calculateEmployeeLoad(int employeeId, LocalDate weekStart) {
        LocalDate weekEnd = weekStart.plusDays(6);
        double total = 0;

        for (Assignment assignment : assignmentRepository.findByEmployeeId(employeeId)) {
            Task task = taskRepository.findById(assignment.getTaskId());

            if (task != null && overlapsWeek(task, weekStart, weekEnd)) {
                total += assignment.getAssignedHours();
            }
        }

        return total;
    }

    // Dette er til US10, som sammenligner tildelte timer med den ugentlige kapacitet
    public boolean isOverloaded(int employeeId, LocalDate weekStart) {
        Employee employee = employeeRepository.findById(employeeId);

        if (employee == null) {
            return false;
        }

        return calculateEmployeeLoad(employeeId, weekStart) > employee.getWeeklyCapacity();
    }

    // Opgaven tæller med, hvis dens periode overlapper ugen
    private boolean overlapsWeek(Task task, LocalDate weekStart, LocalDate weekEnd) {
        if (task.getStartDate() == null || task.getDeadline() == null) {
            return false;
        }

        return !task.getStartDate().isAfter(weekEnd) && !task.getDeadline().isBefore(weekStart);
    }
}
