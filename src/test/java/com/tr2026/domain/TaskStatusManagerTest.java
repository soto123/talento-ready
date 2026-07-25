package com.tr2026.domain;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import com.tr2026.domain.TaskStatusManager;
import com.tr2026.domain.exception.InvalidStatusException;



import org.junit.jupiter.api.DisplayName;

@DisplayName("Gestor de status tareas (TaskStatusManager)")

public class TaskStatusManagerTest {
    /* 
    @Test
    @DisplayName("Debe lanzar InvalidStatusException cuando el status de la tarea no es valido para los incluidos")
    
    public void shouldThrowInvalidExceptionWhenStatusIsInvalid(){
        int status = 10;

        TaskStatusManager taskStatusManager = new TaskStatusManager();

        // Act & Assert: Ejecutar y verificar que se cumpla el contrato de negocio
        // AssertThrows = asegurate que esto falle
        
        assertThrows(InvalidStatusException.class,()->{
            taskStatusManager.checkStatus(status);
        });
        
    }
    */
    @ParameterizedTest
    @ValueSource(ints = {3, 20})

    // iterara sobre el source:

    @DisplayName("Debe lanzar InvalidStatusException cuando el status es superior a 2")
    public void shouldThrownInvalidStatusExceptionWhenStatusIsMoreThanTwo(int status){
        // Arrange
        EmailNotifier emailNotifier = Mockito.mock(EmailNotifier.class);
        TaskStatusManager taskStatusManager = new TaskStatusManager(emailNotifier);

        // Act & Assert
        assertThrows(InvalidStatusException.class, ()->{
            taskStatusManager.checkStatus(status);
        });
    }
}

