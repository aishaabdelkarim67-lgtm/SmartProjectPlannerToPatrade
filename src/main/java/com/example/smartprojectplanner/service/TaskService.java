package com.example.smartprojectplanner.service;

import com.example.smartprojectplanner.model.Task;
import com.example.smartprojectplanner.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Opret opgave
    public void save(Task task) {
        validateEstimateAndDates(task.getEstimatedHours(),task.getStartDate(), task.getDeadline());
        taskRepository.save(task);
    }



    // Hent alle opgaver
    public List<Task> findAll() {
        return taskRepository.findAll();
    }

    // Hent opgaver under et bestemt delprojekt
    public List<Task> findBySubProjectId(int subProjectId) {
        return taskRepository.findBySubProjectId(subProjectId);
    }

    // Find opgave via ID
    public Task findById(int id) {
        return taskRepository.findById(id);
    }

    // Opdater opgave
    public void update(Task task) {
        taskRepository.update(task);
    }

    // Slet opgave
    public void deleteById(int id) {
        taskRepository.deleteById(id);
    }

    // Dette er til US 6, som afviser negative timer og slutdato før startdato
    private void validateEstimateAndDates(double estimatedHours, LocalDate startDate, LocalDate deadline) {
        if (estimatedHours != null && estimatedHours < 0) {
            throw new IllegalArgumentException("Estimerede timer må ikke være negative");
        }
        {
            if (startDate != null && deadline != null && deadline.isBefore(startDate)) {
                throw new IllegalArgumentException("sludatoen må ikke lægge før startdatoen");
            }

        }
    }
}
