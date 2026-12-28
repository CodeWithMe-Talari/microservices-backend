package com.paymentservice.service;

import com.paymentservice.PaymentRepository;
import com.paymentservice.entity.Payments;
import com.paymentservice.event.OrderCreatedEvent;
import com.paymentservice.model.PaymentStatus;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository){
        this.paymentRepository = paymentRepository;
    }

    @Transactional
    public PaymentStatus processPayment(OrderCreatedEvent event) {

        System.out.println(
                "Processing payment for Order: " + event.orderId()
        );

        // 1. Check whether payment already exists
        var existingPayment =
                paymentRepository.findByOrderId(event.orderId());

        if (existingPayment.isPresent()) {
            System.out.println(
                    "Payment already exists for order: " + event.orderId()
            );

            return existingPayment.get().getStatus();
        }

        // 2. Determine payment status
        PaymentStatus status;

        if (event.productId() == 2L) {
          throw new RuntimeException("Simulated payment gateway unavailable");
        }
        status = PaymentStatus.SUCCESS;
        // 3. Create payment record
        Payments payment = new Payments();

        payment.setOrderId(event.orderId());
        payment.setAmount(event.totalPrice());
        payment.setStatus(status);

        // 4. Save to MySQL
        paymentRepository.save(payment);

        System.out.println(
                "Payment saved successfully for order: " + event.orderId()
        );

        return status;
    }
}
