package com.tr2026.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import com.tr2026.domain.PurchaseService;
import com.tr2026.domain.SmsNotifier;

@DisplayName("Servicio de Compras (PurchaseService)")
public class PurchaseServiceTest {
  @Test
  @DisplayName("Debe invocar al notificador exactamente una vez tras una compra exitosa")
  public void shouldInvokeNotifierExactlyOnceUponSuccessfulPurchase() {
    // Arrange
    SmsNotifier notifierMock = Mockito.mock(SmsNotifier.class);
    PurchaseService purchaseService = new PurchaseService(notifierMock);

    // Act
    purchaseService.processPurchase("+56912341234", "Ticket 01");

    // Assert
    Mockito.verify(notifierMock, Mockito.times(1)).sendMessage("+56912341234", "Ticket 01");
  }
}
