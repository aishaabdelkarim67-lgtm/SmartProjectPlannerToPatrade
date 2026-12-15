package com.example.smartprojectplanner.model;

public class Employee {

    private int id;
    private String name;
    private String competence;
    private double weeklyCapacity;

    public Employee(int id, String name, String competence, double weeklyCapacity) {
        this.id = id;
        this.name = name;
        this.competence = competence;
        this.weeklyCapacity = weeklyCapacity;
    }
    public Employee() {
    }

    public double getWeeklyCapacity() {
        return weeklyCapacity;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public String getCompetence() {
        return competence;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCompetence(String competence) {
        this.competence = competence;
    }

    public void setWeeklyCapacity(double weeklyCapacity) {
        this.weeklyCapacity = weeklyCapacity;
    }

    public void setId(int id) {
        this.id = id;
    }
}
