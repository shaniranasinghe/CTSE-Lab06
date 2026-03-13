package com.sliit.microservices.billingservice.listener;

import com.sliit.microservices.billingservice.dto.OrderCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class BillingEventListener {

    private static final Logger logger = LoggerFactory.getLogger(BillingEventListener.class);

    @KafkaListener(topics = "order-topic", groupId = "billing-group")
    public void handleOrderCreated(OrderCreatedEvent event) {
        logger.info("Invoice generated for order {}, item {}, quantity {}",
                event.getOrderId(), event.getItem(), event.getQuantity());
    }
}
