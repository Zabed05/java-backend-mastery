package com.zabed;

public class OrderService {

    private PaymentService paymentService;

    // Constructor Injection
    public OrderService(PaymentService paymentService){
        this.paymentService = paymentService;
    }

//    // Setter Injection
//    public void setPaymentService(PaymentService paymentService) {
//        this.paymentService = paymentService;
//    }

    public void placeOrder(){
        paymentService.pay();

        System.out.println("Order Placed");
    }
}
