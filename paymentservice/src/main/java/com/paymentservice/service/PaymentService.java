package com.paymentservice.service;

import com.paymentservice.event.OrderCreatedEvent;
import com.paymentservice.model.PaymentStatus;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    public PaymentStatus processPayment (OrderCreatedEvent event){

        System.out.println("Processing payment for Order :" +event.orderId());

//        if(event.totalPrice() != null && event.totalPrice().doubleValue() > 0){
//            System.out.println("payment is successful");
//
//            return PaymentStatus.SUCCESS;
//        }
        if(event.productId() == 2L){
            return PaymentStatus.FAILED;
        }
        return PaymentStatus.SUCCESS;
    }
}
