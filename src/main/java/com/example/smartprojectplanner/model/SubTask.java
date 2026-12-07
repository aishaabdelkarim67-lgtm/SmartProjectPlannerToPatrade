package com.example.smartprojectplanner.model;

public class SubTask {
    private int id;
    private String name;
    private int taskId;

public SubTask(){

}
    public SubTask(int id, String name, int taskId) {
        this.id = id;
        this.name = name;
        this.taskId = taskId;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getTaskid(){
        return taskId;
    }

    public void setId( int id){
        this.id=id;}

    public void setName(String name){
        this.name=name;
    }


    public void setTaskId(int taskId){
        this.taskId=taskId;
    }


}







































