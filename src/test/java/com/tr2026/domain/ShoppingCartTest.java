package com.tr2026.domain;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.tr2026.domain.ShoppingCart;

import org.junit.jupiter.api.DisplayName;

@DisplayName("Carrito de Compras (ShoppingCart)")
public class ShoppingCartTest {

    @Test
    @DisplayName("Debe inicializar el carrito con total cero y lista vacía")
    public void shouldInitializeCartWithZeroTotalAndEmptyListAndNameCarrito() {
        // Arrange
        ShoppingCart cart = new ShoppingCart();

        // Act
        double actualTotal = cart.getTotal();
        boolean isListEmpty = cart.getItems().isEmpty();

        //Assert
        assertEquals(0.0, actualTotal, "The initial cart total must be 0.0");
        assertTrue(isListEmpty, "The initial ticket list must be empty");
    }
}
