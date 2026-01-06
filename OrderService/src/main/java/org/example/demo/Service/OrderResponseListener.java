package org.example.demo.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.OrderEvent;
import org.example.demo.Repo.OrderRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderResponseListener {

    private final OrderRepository orderRepository;

    @KafkaListener(topics = "payment-result-topic", groupId = "order-group")
    public void handlePaymentResult(OrderEvent event) {
        log.info("Received payment result for order: {}", event.orderId());

        orderRepository.findById(event.orderId()).ifPresent(order -> {

            if ("PAID".equals(event.status())) {
                order.setStatus("CONFIRMED");
                log.info("Order {} confirmed!", event.orderId());
            } else if ("PAYMENT_FAILED".equals(event.status())) {
                order.setStatus("REJECTED");
                log.warn("Order {} rejected due to payment failure", event.orderId());
            }

            orderRepository.save(order);
        });
    }
}