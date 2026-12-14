package com.example.smartprojectplanner.controller;

import com.example.smartprojectplanner.model.Task;
import com.example.smartprojectplanner.service.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class TaskController {

    private final TaskService taskService;

    // Constructor til at hente TaskService
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // Viser forsiden med delprojekter
    @GetMapping("/subprojects")
    public String showSubprojects(Model model) {
        return "subprojects";
    }

    // Viser alle opgaver under et bestemt delprojekt
    @GetMapping("/subprojects/{subProjectId}/tasks")
    public String showTasks(@PathVariable Integer subProjectId, Model model) {

        model.addAttribute("subProjectId", subProjectId);
        model.addAttribute("tasks", taskService.findBySubProjectId(subProjectId));

        return "tasks";
    }

    // Viser formularen til oprettelse af en ny opgave eller delopgave
    @GetMapping("/subprojects/{subProjectId}/tasks/new")
    public String showCreateForm(@PathVariable Integer subProjectId,
                                 @RequestParam(required = false) Integer parentId,
                                 Model model) {

        Task task = new Task();
        task.setSubProjectId(subProjectId);
        task.setParentTaskId(parentId);

        model.addAttribute("task", task);
        model.addAttribute("tasks", taskService.findBySubProjectId(subProjectId));

        return "create-task";
    }

    // Opretter og gemmer en ny opgave
    @PostMapping("/subprojects/{subProjectId}/tasks")
    public String createTask(@PathVariable Integer subProjectId,
                             @ModelAttribute Task task) {

        task.setSubProjectId(subProjectId);
        taskService.save(task);

        return "redirect:/subprojects/" + subProjectId + "/tasks";
    }

    // Henter en eksisterende opgave og viser redigeringsformularen
    @GetMapping("/tasks/{id}/edit")
    public String showEditForm(@PathVariable int id, Model model) {

        Task task = taskService.findById(id);

        if (task == null) {
            return "redirect:/";
        }

        model.addAttribute("task", task);
        model.addAttribute("tasks", taskService.findBySubProjectId(task.getSubProjectId()));

        return "edit-task";
    }

    // Opdaterer en eksisterende opgave med de nye oplysninger
    @PostMapping("/tasks/{id}/edit")
    public String updateTask(@PathVariable int id,
                             @ModelAttribute Task task) {

        task.setId(id);
        taskService.update(task);

        return "redirect:/subprojects/" + task.getSubProjectId() + "/tasks";
    }

    // Sletter en opgave
    @PostMapping("/tasks/{id}/delete")
    public String deleteTask(@PathVariable int id,
                             @RequestParam int subProjectId) {

        taskService.deleteById(id);

        return "redirect:/subprojects/" + subProjectId + "/tasks";
    }
}