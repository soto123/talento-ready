package com.tr2026.domain;

public interface EmailNotifier {
    public void sendEmail(String email, String content);
}
