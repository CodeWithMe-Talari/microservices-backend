package com.paymentservice.consumer;

import com.paymentservice.event.OrderCreatedEvent;
import com.paymentservice.model.PaymentStatus;
import com.paymentservice.service.PaymentService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Service;

@Service
public class OrderEventConsumer {

    private final PaymentService paymentService;

    public OrderEventConsumer(PaymentService paymentService){
        this.paymentService = paymentService;
    }

    @KafkaListener(
            topics = "order-events",
            groupId = "payment-service-group"
    )
    public void consumeOrderCreated(OrderCreatedEvent event, Acknowledgment acknowledgment) {

        try {
            System.out.println("Payment Service received event");
            PaymentStatus status = paymentService.processPayment(event);

            System.out.println("Order ID: " + event.orderId());
            System.out.println("Payment status : "+status);

            acknowledgment.acknowledge();
        } catch (Exception e) {
            System.err.println("Payment processing failed: " + e.getMessage());
            throw e;
        }

    }
}