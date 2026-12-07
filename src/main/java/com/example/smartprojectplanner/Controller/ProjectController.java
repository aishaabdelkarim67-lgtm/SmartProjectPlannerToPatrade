package com.example.smartprojectplanner.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;


@Controller

public class ProjectController {

    @GetMapping("/projects/{id}/edit")
    public String showEditForm(@PathVariable int id, Model model) {
        return "edit-project";
    }

    @GetMapping("/projects/{id}/delete")
    public String showDeleteForm(@PathVariable int id, Model model ) {return "delete-project";}

    @PostMapping("/project/{id}/edit")
    public String updateProject(@PathVariable int id, Model model){ return "redirect: /project";
    }
    @PostMapping("/project/{id}/delete")
    public String deleteProject(@PathVariable int id){
        return "redirect:/projects";
    }






}
