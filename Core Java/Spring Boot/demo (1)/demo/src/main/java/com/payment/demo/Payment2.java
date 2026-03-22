package com.payment.demo;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "pay.provider", havingValue = "PhonePay")
public class Payment2 implements payment{

    @Override
    public String pay() {
        String payment = "PhonePay Payment";

        System.out.println("Payment done : "+payment);

        return  payment;
    }
}
