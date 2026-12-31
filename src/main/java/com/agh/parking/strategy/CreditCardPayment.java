package com.agh.parking.strategy;

public class CreditCardPayment implements Payment{
    @Override
    public boolean pay(double amount) {
        System.out.println("Amount "+ amount +" has been paid via Credit Card " );
        return true;
    }
}
