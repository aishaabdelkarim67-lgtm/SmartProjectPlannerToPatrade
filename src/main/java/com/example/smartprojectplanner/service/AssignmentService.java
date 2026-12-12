package com.example.smartprojectplanner.service;

import com.example.smartprojectplanner.model.Assignment;
import com.example.smartprojectplanner.model.Task;
import com.example.smartprojectplanner.repository.AssignmentRepository;
import com.example.smartprojectplanner.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final TaskRepository taskRepository;

    public AssignmentService(AssignmentRepository assignmentRepository, TaskRepository taskRepository) {
        this.assignmentRepository = assignmentRepository;
        this.taskRepository = taskRepository;
    }

    // Tildel medarbejder til opgave
    public void assignEmployee(Assignment assignment) {
        validateAssignment(assignment);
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

    // Find opgave via ID
    public Task getTaskById(int taskId) {
        return taskRepository.findById(taskId);
    }

    // Dette er til US 9, som afviser negative tildelte timer og opgaver, der ikke findes
    private void validateAssignment(Assignment assignment) {
        if (assignment.getAssignedHours() < 0) {
            throw new IllegalArgumentException("Tildelte timer må ikke være negative");
        }
        if (taskRepository.findById(assignment.getTaskId()) == null) {
            throw new IllegalArgumentException("Opgaven findes ikke");
        }
    }
}