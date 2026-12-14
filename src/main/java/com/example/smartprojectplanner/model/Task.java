package com.example.smartprojectplanner.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Task {
    private int id;
    private int subProjectId;
    private Integer parentTaskId;
    private String name;
    private LocalDate startDate;
    private LocalDate deadline;



    public Task(){
    }

    public Task( int id, int subProjectId, Integer parentTaskId,String name, LocalDate startDate, LocalDate deadline ) {
    this.id=id;
    this.subProjectId=subProjectId;
    this.parentTaskId=parentTaskId;
    this.name=name;
    this.startDate= startDate;
    this.deadline=deadline;
    }


    public int getId(){
        return id;
    }


  public int getSubProjectId(){
    return subProjectId;
    }

    public Integer getParentTaskId() {
        return parentTaskId;
    }


    public String getName(){
        return name;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setId(int id){
        this.id=id;}


    public void setSubProjectId(int subProjectId){
        this.subProjectId=subProjectId;
    }

    public void setParentTaskId(Integer parentTaskId) {
        this.parentTaskId = parentTaskId;
    }

    public void setName(String name){
        this.name=name;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }
}







