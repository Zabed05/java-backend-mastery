package com.zabed;

public class PaymentService {
    private String type;
    private int retryCount;

    public PaymentService(String type, int retryCount){
        this.type = type;
        this.retryCount = retryCount;
    }

    public void pay(){
        System.out.println("Payment done");
        System.out.println("Payment type is " + type + " with " + retryCount + " counts");
    }
}
