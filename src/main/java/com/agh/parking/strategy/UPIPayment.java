package com.agh.parking.strategy;

import org.springframework.context.annotation.Primary;

@Primary
public class UPIPayment implements Payment{
    @Override
    public boolean pay(double amount) {
        System.out.println("Amount "+ amount +" has been paid via UPI " );
        return true;
    }
}
