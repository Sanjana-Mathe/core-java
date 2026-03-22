package com.payment.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class OnlinePaymentApplication implements CommandLineRunner{

	public static void main(String[] args) {

        SpringApplication.run(OnlinePaymentApplication.class, args); }

//    @Autowired
    private payment p ;

    public OnlinePaymentApplication(payment p) {
        this.p = p;
    }

    @Override
    public void run(String... args) throws Exception {
        String Payments = p.pay();
        System.out.println("Payment From : "+ Payments);
    }


}
