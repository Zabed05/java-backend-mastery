package com.zabed;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


public class Main {
    static void main() {
//        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        ApplicationContext context = new ClassPathXmlApplicationContext("appConfig.xml");

        // get bean by type
//        OrderService orderService = context.getBean(OrderService.class);

        // We can also fetch by id like this --> (this is called get bean by id/name)
//        OrderService orderService = (OrderService) context.getBean("orderService");

        //We can also do like this -->
        OrderService orderService = context.getBean("orderService", OrderService.class);

//        PaymentService paymentService = context.getBean("payment", PaymentService.class);
//        paymentService.pay();

        orderService.placeOrder();

        UserService userService = context.getBean(UserService.class);
        System.out.print(userService.getUsersName());
    }
}
