package com.zabed;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        OrderService order = context.getBean(OrderService.class);

        OrderService order2 = context.getBean(OrderService.class);

        System.out.println(order == order2); //In singleton its giving true, so this order and order2 reference same object
        // but in prototype, its giving false

        CartService cart = context.getBean(CartService.class);
        System.out.println(cart.getValue(1));

//        context.close();
    }
}
