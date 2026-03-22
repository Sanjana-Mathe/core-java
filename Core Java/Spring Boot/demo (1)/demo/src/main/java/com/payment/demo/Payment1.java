package com.payment.demo;


import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "pay.provider", havingValue = "GPay")
public class Payment1 implements payment{

    @Override
    public String pay() {
        String payment = "GPay Payment";

        System.out.println("Payment done : "+payment);

        return  payment;
    }
}
