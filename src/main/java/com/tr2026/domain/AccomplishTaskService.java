package com.tr2026.domain;

import com.tr2026.domain.EmailNotifier;


public class AccomplishTaskService {
    
    private final EmailNotifier emailNotifier;

    public AccomplishTaskService( EmailNotifier emailNotifier ){
        this.emailNotifier = emailNotifier;
    }

    public void accomplishTask(String email, String taskId, Task task){
        task.updateStatus(1);
        this.emailNotifier.sendEmail(email, "Tarea "+taskId+" completada");
    }
    
}
