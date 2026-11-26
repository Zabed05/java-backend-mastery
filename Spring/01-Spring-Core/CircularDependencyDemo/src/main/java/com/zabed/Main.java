package com.zabed;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        OrderService order = context.getBean(OrderService.class);
        order.placeOrder();

        // here circular dependency happens. OrderService wants PaymentService and PaymentService needs OrderService,
        // so it not resolves.

        // It can be resolves via Field Injection (but this type of code practice is not good)
        // So do not solve Circular Dependency, avoid it.
    }
}
