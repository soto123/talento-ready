package com.tr2026.domain;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import com.tr2026.domain.PurchaseValidator;
import com.tr2026.domain.exception.InvalidQuantityException;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;

@DisplayName("Validador de Compras (PurchaseValidator)")
public class PurchaseValidatorTest {

    @ParameterizedTest
    @ValueSource(ints = {0, -1})

    // iterara sobre el source:
    // primero evaluara el 0
    // despues el -1
    // por ultimo el -50

    @DisplayName("Debe lanzar InvalidQuantityException cuando la cantidad es menor o igual a cero")
    public void shouldThrownInvalidQuantityExceptionWhenQuantityIsLessOrEqualToZero(int invalidQuantity){
        // Arrange
        PurchaseValidator validator = new PurchaseValidator();

        // Act & Assert
        assertThrows(InvalidQuantityException.class, ()->{
            validator.processQuantity(invalidQuantity);
        });

    }

}
