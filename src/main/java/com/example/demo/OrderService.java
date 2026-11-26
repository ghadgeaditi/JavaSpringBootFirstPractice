package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private PaymentServiceIntrface paymentServiceIntrface;

    //Setter getter dependancy injuction
//    public void setPaymentServiceIntrface(PaymentServiceIntrface paymentServiceIntrface) {
//        this.paymentServiceIntrface = paymentServiceIntrface;
//    }
     // Constructor dependancy injuction
    public OrderService(PaymentServiceIntrface paymentServiceIntrface) {
        this.paymentServiceIntrface = paymentServiceIntrface;
    }
    public void placeOrder() {
        paymentServiceIntrface.proceessPayment(100);
    }
}
