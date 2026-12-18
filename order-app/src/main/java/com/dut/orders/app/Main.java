package com.dut.orders.app;

import com.dut.orders.processing.OrderProcessor;
import com.dut.orders.storage.model.Clothing;
import com.dut.orders.storage.model.Electronics;
import com.dut.orders.storage.model.Product;
import com.github.javafaker.Faker;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Faker faker = new Faker();
        List<Product> orders = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            orders.add(Electronics.builder()
                    .name(faker.commerce().productName())
                    .price(Double.parseDouble(faker.commerce().price().replace(",", ".")))
                    .warrantyMonths(faker.number().numberBetween(6, 36))
                    .build());

            orders.add(Clothing.builder()
                    .name(faker.commerce().productName())
                    .price(Double.parseDouble(faker.commerce().price().replace(",", ".")))
                    .size(faker.options().option("S", "M", "L", "XL"))
                    .build());
        }

        OrderProcessor<Product> processor = new OrderProcessor<>();
        ExecutorService executor = Executors.newFixedThreadPool(4);

        orders.forEach(order -> executor.submit(() -> processor.processOrder(order)));

        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.SECONDS);

        System.out.println("\nClothing orders:");
        orders.stream()
                .filter(p -> p instanceof Clothing)
                .forEach(System.out::println);
    }
}
