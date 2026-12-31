package com.agh.parking.strategy;

public class DebitCard implements Payment{
    @Override
    public boolean pay(double amount) {
        System.out.println("Amount "  + amount +" has been paid via DebitCard");
        return true;
    }
}
