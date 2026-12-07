
package com.example.smartprojectplanner.service;

import com.example.smartprojectplanner.model.Task;
import com.example.smartprojectplanner.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Opret opgave
    public void save(Task task) {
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
}

