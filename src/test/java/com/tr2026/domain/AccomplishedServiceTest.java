package com.tr2026.domain;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import com.tr2026.domain.EmailNotifier;
import com.tr2026.domain.AccomplishedService;

import org.junit.jupiter.api.DisplayName;

@DisplayName("Servicio de Completar Tareas (AccomplishedService)")

public class AccomplishedServiceTest {
    


    private static class DummyNotifier implements EmailNotifier {
        @Override
        public void sendEmail(String email, String Message){
            //no actuo solo simulo que corro el metodo
        }
    }

    @Test
    @DisplayName("Debe fallar al copmletado con taskId inválido")
    public void shouldFailWhenProcessingAccomplishedWithInvalidTaskId(){
        //Arrange
        EmailNotifier dummyNotifier = new DummyNotifier();
        AccomplishedService accomplishedService = new AccomplishedService(dummyNotifier);
        

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            accomplishedService.processAccomplished("", "no es email");
        }, "Debería fallar si el taskId es incorrecto");
    }
}


