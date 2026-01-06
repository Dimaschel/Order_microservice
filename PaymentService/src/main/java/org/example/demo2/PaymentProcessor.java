package org.example.demo2;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.OrderEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentProcessor {

    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;
    private final PaymentRepository paymentRepository;

    @KafkaListener(topics = "order-topic", groupId = "payment-group")
    public void processPayment(OrderEvent event) {
        log.info("Processing payment for order: {}", event.orderId());

        String finalStatus;
        if (event.amount().compareTo(new BigDecimal("1000")) > 0) {
            log.warn("Payment failed for order {}: Amount too high", event.orderId());
            finalStatus = "PAYMENT_FAILED";
        } else {
            log.info("Payment success for order {}", event.orderId());
            finalStatus = "PAID";
        }

        Payment payment = new Payment();
        payment.setOrderId(event.orderId());
        payment.setUserId(event.userId());
        payment.setAmount(event.amount());
        payment.setStatus(finalStatus);
        paymentRepository.save(payment);

        OrderEvent response = new OrderEvent(
                event.orderId(),
                event.userId(),
                event.amount(),
                finalStatus
        );

        kafkaTemplate.send("payment-result-topic", response.orderId().toString(), response);
    }
}
