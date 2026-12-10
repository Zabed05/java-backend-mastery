package com.zabed.demo;

import org.springframework.stereotype.Component;

@Component
public class PaymentGateway {

    private PaymentProperties paymentProperties;

    public PaymentGateway(PaymentProperties paymentProperties){
        this.paymentProperties = paymentProperties;
    }

    public String getType(){
        return paymentProperties.getType();
    }

    public int getRetryCount(){
        return paymentProperties.getRetryCount();
    }

    public boolean getIsEnabled(){
        return paymentProperties.isEnabled();
    }

    public int getTimeout(){
        return paymentProperties.getTimeout();
    }

    public void print(){
        System.out.println("Payment type: " + getType());
        System.out.println("retry-count: " + getRetryCount());
        System.out.println("isEnabled: " + getIsEnabled());
        System.out.println("Timeout: " + getTimeout());
    }
}


//    private String type;
//    private int retryCount;
//
//    public PaymentGateway(@Value("${paymentGateway.type:Razorpay}") String type,
//                          @Value("${paymentGateway.retry-count}") int retryCount) {
//        this.type = type;
//        this.retryCount = retryCount;
//    }

// @Value --> value comes from application.properties file (It basically autowired)
//(@Value("${paymentGateway.type:Razorpay}") --> here after : is default value, means if "paymentGateway.type" is not set on application.properties file then default value will set
// we can do this in constructor, field and setter field also