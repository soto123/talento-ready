package com.tr2026.domain;

public interface MessageNotifier {
    void sendNotification(String destination, String message);
}
