
package com.orderservice.event;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderEventProducer {

    private static final String TOPIC = "order-events";

    private final KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate;

    public OrderEventProducer(
            KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishOrderCreated(OrderCreatedEvent event) {

        kafkaTemplate.send(
                TOPIC,
                String.valueOf(event.orderId()),
                event
        ).whenComplete((result, exception) -> {

            if (exception != null) {
                System.err.println(
                        "Failed to publish order event: "
                                + exception.getMessage()
                );
            } else {
                System.out.println(
                        "Order event published successfully. Order ID: "
                                + event.orderId()
                );
            }
        });
    }
}
