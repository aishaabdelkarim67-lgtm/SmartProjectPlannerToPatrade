package com.example.smartprojectplanner.controller;

import com.example.smartprojectplanner.model.Task;
import com.example.smartprojectplanner.model.Assignment;
import com.example.smartprojectplanner.service.TaskService;
import com.example.smartprojectplanner.service.AssignmentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.HashMap;

@Controller
public class TaskController {

    private final TaskService taskService;
    private final AssignmentService assignmentService;

    // Constructor til at hente services
    public TaskController(TaskService taskService, AssignmentService assignmentService) {
        this.taskService = taskService;
        this.assignmentService = assignmentService;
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



        model.addAttribute("totalHour",taskService.calculateTotalHours(subProjectId));

        Map<Integer, Double> dailyHours = new HashMap<>();

        for(Task task : taskService.findBySubProjectId(subProjectId)){
            dailyHours.put(task.getId(),
                    taskService.calculateDailyHours(task));
        }

       model.addAttribute("dailyHours", dailyHours);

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
                             @ModelAttribute Task task,
                             Model model) {

        task.setSubProjectId(subProjectId);

        try {
            taskService.save(task);
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("tasks", taskService.findBySubProjectId(subProjectId));
            return "create-task";
        }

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
                             @ModelAttribute Task task,
                             Model model) {

        task.setId(id);

        try {
            taskService.update(task);
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("tasks",
                    taskService.findBySubProjectId(task.getSubProjectId()));
            return "edit-task";
        }

        return "redirect:/subprojects/" + task.getSubProjectId() + "/tasks";
    }

    // Sletter en opgave
    @PostMapping("/tasks/{id}/delete")
    public String deleteTask(@PathVariable int id,
                             @RequestParam int subProjectId) {

        taskService.deleteById(id);

        return "redirect:/subprojects/" + subProjectId + "/tasks";
    }

    // Viser formularen til tildeling af medarbejder til en opgave
    @GetMapping("/tasks/{id}/assign")
    public String showAssignForm(@PathVariable int id, Model model) {

        Task task = taskService.findById(id);

        if (task == null) {
            return "redirect:/";
        }

        model.addAttribute("task", task);
        model.addAttribute("employees", assignmentService.getAllEmployees());
        model.addAttribute("assignment", new Assignment());

        return "assign-employee";
    }

    // Gemmer medarbejdertildeling på en opgave
    @PostMapping("/tasks/{id}/assign")
    public String assignEmployee(@PathVariable int id,
                                 @ModelAttribute Assignment assignment,
                                 Model model) {

        assignment.setTaskId(id);

        try {
            assignmentService.assignEmployee(assignment);
        } catch (IllegalArgumentException e) {

            Task task = taskService.findById(id);

            model.addAttribute("task", task);
            model.addAttribute("employees", assignmentService.getAllEmployees());
            model.addAttribute("assignment", assignment);
            model.addAttribute("error", e.getMessage());

            return "assign-employee";
        }

        return "redirect:/subprojects/"
                + taskService.findById(id).getSubProjectId() + "/tasks";
    }

    // Viser medarbejdertildelinger på en bestemt opgave
    @GetMapping("/tasks/{id}/assignments")
    public String showAssignments(@PathVariable int id, Model model) {

        Task task = taskService.findById(id);

        if (task == null) {
            return "redirect:/";
        }

        model.addAttribute("task", task);
        model.addAttribute("assignments",
                assignmentService.getAssignmentsForTask(id));

        model.addAttribute("employees",
                assignmentService.getAllEmployees());

        return "task-assignments";
    }
}
