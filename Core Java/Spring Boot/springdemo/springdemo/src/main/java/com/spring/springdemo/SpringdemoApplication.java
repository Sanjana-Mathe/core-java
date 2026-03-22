package com.spring.springdemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication  // component scanning 1 per project inside main method
public class SpringdemoApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SpringdemoApplication.class, args);
	}


//    2 types dependency inject : loose coupling


//Field Injection
//    @Autowired
    private final PaymentService paySer ;


//Constructor dependency injection
    public SpringdemoApplication(PaymentService paySer) {
        this.paySer = paySer;
    }




//  CommandLineRunner - to run object
    @Override
    public void run(String[] args) throws Exception{
        String Payment = paySer.pay();
        System.out.println("Payment Done : "+ Payment);
    }
}
