package com.tr2026.domain;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.tr2026.domain.StockManager;
import com.tr2026.domain.exception.OutOfStockException;

import org.junit.jupiter.api.DisplayName;

@DisplayName("Gestor de Inventario (StockManager)")
public class StockManagerTest {

    @Test
    @DisplayName("Debe lanzar OutOfStockException cuando el inventario es insuficiente")
    public void shouldThrowOutOfStockExceptionWhenInventoryIsInsufficient() {
        // Arrange: Preparar el escenario inicial
        int availableStock = 0;
        int requestedQuantity = 1;
        StockManager stockManager = new StockManager();

        // Act & Assert: Ejecutar y verificar que se cumpla el contrato de negocio
        // AssertThrows = asegurate que esto falle
        assertThrows(OutOfStockException.class, () -> {
            stockManager.checkAvailability(availableStock, requestedQuantity);
        });
    }
}
