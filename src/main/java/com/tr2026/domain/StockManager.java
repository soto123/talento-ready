package com.tr2026.domain;

import com.tr2026.domain.exception.OutOfStockException;

public class StockManager {

    public void checkAvailability(int stock, int quantity) {
        if (stock < quantity) {
            throw new OutOfStockException(
                "Operation rejected: Insufficient stock."
            );
        }
    }
}
