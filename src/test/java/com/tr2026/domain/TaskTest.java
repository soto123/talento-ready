package com.tr2026.domain;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

public class TaskTest {
    @Test
    @DisplayName("Debe inicializar la tarea con estado cero, priordad 0 y nombre string vacio")
    public void shouldInitializeTaskWithZeroStatusZeroPriorityAndStringForName() {
        // Arrange
        Task task = new Task();

        // Act
        int status = task.getStatus();
        String name = task.getName();
        int priority = task.getPriority();
        

        //Assert
        assertEquals(0, status);
        assertEquals("", name);
        assertEquals(0, priority);
    }
}
