package org.example.demo.Service;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.example.demo.Entity.Order;
import org.example.demo.Mapper.OrderMapper;
import org.example.demo.Repo.OrderRepository;
import org.example.OrderEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository repository;
    private final OrderMapper mapper;
    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;

    @Transactional
    public void createOrder(BigDecimal amount, Long userId) {
        Order order = new Order();
        order.setAmount(amount);
        order.setUserId(userId);
        order.setStatus("CREATED");
        repository.save(order);

        OrderEvent event = mapper.toEvent(order);
        kafkaTemplate.send("order-topic", event.orderId().toString(), event);
    }
}