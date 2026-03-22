package com.spring.springdemo;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

//Any one use because all are beans :

//@Component
@Controller
//@Service
//@RestController
//@Repository

@ConditionalOnProperty(name = "payment.provider", havingValue = "PhonePay")
public class PhonePay implements PaymentService {

    @Override
    public String pay() {
        String Payment = "PhonePay Payment";
        System.out.println("Payment from : "+Payment);
        return Payment;
    }
}
