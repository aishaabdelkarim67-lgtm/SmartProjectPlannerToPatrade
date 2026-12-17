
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

    public PlanningService(EmployeeRepository employeeRepository,
                           AssignmentRepository assignmentRepository,
                           TaskRepository taskRepository) {
        this.employeeRepository = employeeRepository;
        this.assignmentRepository = assignmentRepository;
        this.taskRepository = taskRepository;
    }

    // US10: Beregn medarbejderens samlede tildelte timer for ugen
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

    // US10: Kontroller om medarbejderen er overbelastet
    public boolean isOverloaded(int employeeId, LocalDate weekStart) {
        Employee employee = employeeRepository.findById(employeeId);

        if (employee == null) {
            return false;
        }

        return calculateEmployeeLoad(employeeId, weekStart)
                > employee.getWeeklyCapacity();
    }

    // US12: Sammenlign tildelte timer med kapacitet
    public boolean isOverloaded(double assignedHours, double capacity) {
        return assignedHours > capacity;
    }

    // US12: Beregn antal timer over kapaciteten
    public double calculateOverload(double assignedHours, double capacity) {
        if (isOverloaded(assignedHours, capacity)) {
            return assignedHours - capacity;
        }

        return 0;
    }

    // US12: Vis advarsel ved overbelastning
    public String getOverloadWarning(double assignedHours, double capacity) {
        if (isOverloaded(assignedHours, capacity)) {
            return "Medarbejderen er overbelastet";
        }

        return "";
    }

    // Kontroller om opgaven overlapper den valgte uge
    private boolean overlapsWeek(Task task, LocalDate weekStart, LocalDate weekEnd) {
        if (task.getStartDate() == null || task.getDeadline() == null) {
            return false;
        }

        return !task.getStartDate().isAfter(weekEnd)
                && !task.getDeadline().isBefore(weekStart);
    }
}
