package com.example.smartprojectplanner.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.ui.Model;


@Controller

public class ProjectController {

    @GetMapping("/projects/{id}/edit")
    public String showEditForm(@PathVariable int id, Model model ) {
        return "edit-project";
    }

    @GetMapping("/projects/{id}/delete")
    public String showDeleteForm(@PathVariable int id, Model model ){


        return "delete-project";


    }





}
