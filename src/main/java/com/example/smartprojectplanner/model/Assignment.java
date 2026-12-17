package com.example.smartprojectplanner.model;

public class Assignment {
    private int id;
    private Integer taskId;
    private Integer employeeId;
    private double assignedHours;


public Assignment(){

}

public Assignment( int id, Integer taskId, Integer employeeId, double assignedHours){
    this.id=id;
    this.taskId= taskId;
    this.employeeId= employeeId;
    this.assignedHours=assignedHours;
}

    public int getId() {
        return id;
    }

    public Integer getTaskId() {
        return taskId;
    }

    public Integer getEmployeeId() {
        return employeeId;
    }

    public double getAssignedHours() {
        return assignedHours;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTaskId(Integer taskId) {
        this.taskId = taskId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
    }

    public void setAssignedHours(double assignedHours) {
        this.assignedHours = assignedHours;
    }
}
