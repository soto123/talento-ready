package com.tr2026.domain;

public interface SmsNotifier {
  public void sendMessage(String phoneNumber, String content);
}
