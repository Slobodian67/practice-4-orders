package com.dut.orders.storage.internal;

import com.dut.orders.storage.exception.OrderException;
import com.dut.orders.storage.model.Product;

/**
 * Internal helper class not exported from the order.storage module.
 */
public class InternalStorageGuard {
    public static void checkNotNull(Product product) {
        if (product == null) {
            throw new OrderException("Product cannot be null");
        }
    }
}
