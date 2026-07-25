package com.tr2026.domain;

public class AccomplishedService {

    private final EmailNotifier emailNotifier;

    public AccomplishedService(EmailNotifier emailNotifier){
        this.emailNotifier = emailNotifier;
    }

    public void processAccomplished(String taskId, String customerEmail){
        if(taskId == null || taskId.trim().isEmpty()){
            throw new IllegalArgumentException("Invalid taskID");
        }
        this.emailNotifier.sendEmail(customerEmail, "Se ha completado la tarea "+ taskId);
    }
}
