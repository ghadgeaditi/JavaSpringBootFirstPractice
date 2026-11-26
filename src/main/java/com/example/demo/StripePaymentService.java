package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class StripePaymentService implements PaymentServiceIntrface{
   @Override
    public void proceessPayment(double amount) {
        System.out.println("Stripe");
        System.out.println("Amount:" + amount +"$ paid");
    }
}
