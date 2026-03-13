package com.sliit.microservices.orderservice.service;

import com.sliit.microservices.orderservice.dto.OrderCreatedEvent;
import com.sliit.microservices.orderservice.dto.OrderRequest;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProcessingService {

    private static final Logger logger = LoggerFactory.getLogger(OrderProcessingService.class);
    private static final String ORDER_TOPIC = "order-topic";

    private final KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate;
    private final List<OrderRequest> orders = new CopyOnWriteArrayList<>();

    public OrderProcessingService(KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void processOrder(OrderRequest orderRequest) {
        logger.info("Received order request: orderId={}, item={}, quantity={}",
                orderRequest.getOrderId(), orderRequest.getItem(), orderRequest.getQuantity());

        orders.add(orderRequest);
        logger.info("Order saved in memory: orderId={}", orderRequest.getOrderId());

        OrderCreatedEvent event = new OrderCreatedEvent(
                orderRequest.getOrderId(),
                orderRequest.getItem(),
                orderRequest.getQuantity()
        );

        kafkaTemplate.send(ORDER_TOPIC, orderRequest.getOrderId(), event);
        logger.info("Published OrderCreated event to topic {}: orderId={}", ORDER_TOPIC, orderRequest.getOrderId());
    }

    public List<OrderRequest> getOrders() {
        return orders;
    }
}
