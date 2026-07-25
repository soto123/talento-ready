package com.tr2026.domain;

public class Task {
    // Definir los valores iniciales
    private int status = 0;
    private String name = "";
    private int priority = 0;

    public int getStatus(){
        return this.status;
    }
    public String getName(){
        return this.name;
    }
    public int getPriority(){
        return this.priority;
    }
    public boolean updateStatus(int status){
        this.status = status;
        return true;
    }
}
