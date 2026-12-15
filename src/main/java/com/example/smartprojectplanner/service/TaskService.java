package com.example.smartprojectplanner.service;

import com.example.smartprojectplanner.model.Task;
import com.example.smartprojectplanner.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.time.DayOfWeek;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Opret opgave
    public void save(Task task) {
        validateEstimateAndDates(task.getEstimatedHours(), task.getStartDate(), task.getDeadline());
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
        validateEstimateAndDates(task.getEstimatedHours(), task.getStartDate(), task.getDeadline());
        taskRepository.update(task);
    }

    // Slet opgave
    public void deleteById(int id) {
        taskRepository.deleteById(id);
    }

    // US6: afviser negative timer og slutdato før startdato
    private void validateEstimateAndDates(double estimatedHours, LocalDate startDate, LocalDate deadline) {
        if (estimatedHours < 0) {
            throw new IllegalArgumentException("Estimerede timer må ikke være negative");
        }
        if (startDate != null && deadline != null && deadline.isBefore(startDate)) {
            throw new IllegalArgumentException("Slutdatoen må ikke ligge før startdatoen");
        }
    }

    //US7

    public double calculateTotalHours(int subProjectId) {
        double totalHours = 0;
        for (Task task : taskRepository.findBySubProjectId(subProjectId)) {
            totalHours += task.getEstimatedHours();

        }
        return totalHours;
    }

    public Double calculateDailyHours(Task task) {

        LocalDate start = task.getStartDate();
        LocalDate end = task.getDeadline();

        if (start == null || end == null || end.isBefore(start)) {
            return null;
        }

        int workingDays = 0;

        for (LocalDate date = start; !date.isAfter(end); date = date.plusDays(1)) {
            if (date.getDayOfWeek() !=DayOfWeek.SATURDAY
                && date.getDayOfWeek() != DayOfWeek.SUNDAY){

                workingDays++;
            }
        }

        if (workingDays == 0) {

            return null;
        }

        return task.getEstimatedHours() / workingDays;

    }
}




