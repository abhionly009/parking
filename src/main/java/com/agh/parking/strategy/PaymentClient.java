package com.agh.parking.strategy;

public class PaymentClient {

    Payment payment;

    public boolean makePayment(double amount,Payment type){

       return payment.pay(amount);

    }
}
