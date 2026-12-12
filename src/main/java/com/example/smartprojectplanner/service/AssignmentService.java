package com.example.smartprojectplanner.service;

import com.example.smartprojectplanner.model.Assignment;
import com.example.smartprojectplanner.repository.AssignmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;

    public AssignmentService(AssignmentRepository assignmentRepository) {
        this.assignmentRepository = assignmentRepository;
    }

    // Tildel medarbejder til opgave
    public void assignEmployee(Assignment assignment) {
        validateAssignedHours(assignment.getAssignedHours());
        assignmentRepository.save(assignment);
    }

    // Hent tildelinger for en bestemt medarbejder
    public List<Assignment> getAssignmentsForEmployee(int employeeId) {
        return assignmentRepository.findByEmployeeId(employeeId);
    }

    // Hent tildelinger på en bestemt opgave
    public List<Assignment> getAssignmentsForTask(int taskId) {
        return assignmentRepository.findByTaskId(taskId);
    }

    // Dette er til US 9, som afviser negative tildelte timer
    private void validateAssignedHours(double assignedHours) {
        if (assignedHours < 0) {
            throw new IllegalArgumentException("Tildelte timer må ikke være negative");
        }
    }
}