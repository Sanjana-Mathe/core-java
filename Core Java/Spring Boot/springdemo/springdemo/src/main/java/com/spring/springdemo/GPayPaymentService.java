package com.spring.springdemo;


import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

// Component Scanning - bean
@Component
@ConditionalOnProperty(name = "payment.provider", havingValue = "GPay")
public class GPayPaymentService implements PaymentService{
    public String pay() {
        String Payment = "GPay Payment";
        System.out.println("Payment from : "+Payment);
        return Payment;

    }
}
