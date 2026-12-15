package com.example.smartprojectplanner.model;

public class Assignment {
    private int id;
    private int taskId;
    private int employeeId;
    private double assignedHours;


public Assignment(){

}

public Assignment( int id, int taskId, int employeeId, double assignedHours){
    this.id=id;
    this.taskId= taskId;
    this.employeeId= employeeId;
    this.assignedHours=assignedHours;
}

    public int getId() {
        return id;
    }

    public int getTaskId() {
        return taskId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public double getAssignedHours() {
        return assignedHours;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setAssignedHours(double assignedHours) {
        this.assignedHours = assignedHours;
    }
}
