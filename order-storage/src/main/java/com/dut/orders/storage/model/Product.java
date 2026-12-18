package com.dut.orders.storage.model;

import lombok.Data;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
public abstract class Product {
    private String name;
    private double price;
}
