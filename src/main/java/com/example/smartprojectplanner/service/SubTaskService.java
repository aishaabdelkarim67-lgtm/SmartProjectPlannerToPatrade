
package com.example.smartprojectplanner.service;

import com.example.smartprojectplanner.model.SubTask;
import com.example.smartprojectplanner.repository.SubTaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubTaskService {

    private final SubTaskRepository subTaskRepository;

    public SubTaskService(SubTaskRepository subTaskRepository) {
        this.subTaskRepository = subTaskRepository;
    }

    // Opret delopgave
    public void save(SubTask subTask) {
        subTaskRepository.save(subTask);
    }

    // Hent alle delopgaver
    public List<SubTask> findAll() {
        return subTaskRepository.findAll();
    }

    // Hent delopgaver under en bestemt opgave
    public List<SubTask> findByTaskId(int taskId) {
        return subTaskRepository.findByTaskId(taskId);
    }

    // Find delopgave via ID
    public SubTask findById(int id) {
        return subTaskRepository.findById(id);
    }

    // Opdater delopgave
    public void update(SubTask subTask) {
        subTaskRepository.update(subTask);
    }

    // Slet delopgave
    public void deleteById(int id) {
        subTaskRepository.deleteById(id);
    }
}
