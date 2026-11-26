package com.example.demo;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class PayPalPaymentService implements PaymentServiceIntrface {
    @Override
    public void proceessPayment(double amount) {
        System.out.println("PayPal");
        System.out.println("Amount:" + amount +" $ paid");
    }
}
