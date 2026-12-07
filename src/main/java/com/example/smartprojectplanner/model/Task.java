package com.example.smartprojectplanner.model;

public class Task {
    private int id;
    private String name;
    private int subProjectId;

    public Task(){

    }
    public Task( int id, String name, int subProjectId){
    this.id=id;
    this.name=name;
    this.subProjectId=subProjectId;}

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

  public int getSubProjectId(){
    return subProjectId;
    }

    public void setId( int id){
        this.id=id;}

    public void setName(String name){
        this.name=name;
    }

    public void setSubProjectId(int subProjectId){
        this.subProjectId=subProjectId;
    }

}







