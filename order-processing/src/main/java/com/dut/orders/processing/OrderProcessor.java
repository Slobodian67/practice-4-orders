package com.dut.orders.processing;

import com.dut.orders.storage.exception.OrderException;
import com.dut.orders.storage.model.Product;

public class OrderProcessor<T extends Product> {
    public void processOrder(T product) {
        if (product == null) {
            throw new OrderException("Cannot process null order");
        }
        if (product.getPrice() < 0) {
            throw new OrderException("Invalid price: " + product.getPrice());
        }
        System.out.println("[" + Thread.currentThread().getName() + "] Processed: " + product);
    }
}
