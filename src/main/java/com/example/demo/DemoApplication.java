package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {

       ApplicationContext context = SpringApplication.run(DemoApplication.class, args);
        OrderService orderService = context.getBean(OrderService.class);
        orderService.placeOrder();

        // Dependancy Injunction example with Constructor common and recommonded way
//        OrderService orderService = new OrderService(new StripePaymentService());
//        OrderService orderServicePayPal = new OrderService(new PayPalPaymentService());
        //Setter dependancy injunction
//        orderService.setPaymentServiceIntrface(new PayPalPaymentService());
//        orderService.placeOrder();
//        orderServicePayPal.placeOrder();
    }

}
