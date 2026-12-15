package com.example.smartprojectplanner.model;

import java.time.LocalDate;

public class SubProject {

    private int id;
    private int projectId;
    private String name;
    private String description;
    private String status;
    private LocalDate startDate;
    private LocalDate deadline;

    public SubProject() {

    }

    public SubProject(int id, int projectId, String name, String description, LocalDate startDate, LocalDate deadline, String status) {
            this.id= id;
            this.projectId = projectId;
            this.name = name;
            this.description = description;
            this.startDate = startDate;
            this.deadline = deadline;
            this.status = status;
        }


        public int getId() {
            return id;
        }

        public void setId(int id) {this.id = id;
    }
        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public LocalDate getStartDate() {
            return startDate;
        }

        public void setStartDate(LocalDate startDate) {
            this.startDate = startDate;
        }

        public LocalDate getDeadline() {
            return deadline;
        }

        public void setDeadline(LocalDate deadline) {
            this.deadline = deadline;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public int getProjectId() {return projectId;}

        public void setProjectId(int projectId){this.projectId = projectId;

        }



}
