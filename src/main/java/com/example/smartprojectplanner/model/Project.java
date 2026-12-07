package com.example.smartprojectplanner.model;

import java.time.LocalDate;

public class Project {
    private int id;
    private String name;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;

    public Project() {
    }
    public Project(String name, String description,LocalDate startDate,LocalDate endDate){

        this.name=name;
        this.description=description;
        this.startDate=startDate;
        this.endDate=endDate;

    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getName(){
        return name;
    }


}