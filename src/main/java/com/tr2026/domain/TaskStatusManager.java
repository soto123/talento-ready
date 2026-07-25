package com.tr2026.domain;

import com.tr2026.domain.exception.InvalidStatusException;
import com.tr2026.domain.EmailNotifier;

public class TaskStatusManager {

    private final EmailNotifier emailNotifier;

    public TaskStatusManager(EmailNotifier emailNotifier) {
        this.emailNotifier = emailNotifier;
    }
    public void processAccomplished( String email, String content){
        emailNotifier.sendEmail(email, content);
    }

    

    public void checkStatus(int status){
        switch(status){
            case 0:
                //return "incomplete";
                break;
            case 1:
                //return "complete";
                break;
            case 2:
                //return "cancel";
                break;
            default:
                throw new InvalidStatusException("status cancel");
        }
    }
}