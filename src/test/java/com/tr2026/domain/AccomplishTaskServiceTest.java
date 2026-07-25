package com.tr2026.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import com.tr2026.domain.AccomplishTaskService;
import com.tr2026.domain.EmailNotifier;
import com.tr2026.domain.Task;

public class AccomplishTaskServiceTest {
    @Test
    @DisplayName("Debe invocar al notificador exactamente una vez completado exitoso de la tarea")
    public void shouldInvokeNotifierExactlyOnceTaskAccomplished() {
        // Arrange
        EmailNotifier emailNotifier = Mockito.mock(EmailNotifier.class);
        Task task = new Task();
        AccomplishTaskService accomplishTaskService = new AccomplishTaskService(emailNotifier);


        // Act
        accomplishTaskService.accomplishTask("email", "taskId", task);

        // Assert
        Mockito.verify(emailNotifier,Mockito.times(1)).sendEmail("email","Tarea "+"taskId"+" completada");
  }
}
