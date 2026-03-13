package com.sliit.microservices.inventoryservice.listener;

import com.sliit.microservices.inventoryservice.dto.OrderCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class InventoryEventListener {

    private static final Logger logger = LoggerFactory.getLogger(InventoryEventListener.class);

    @KafkaListener(topics = "order-topic", groupId = "inventory-group")
    public void handleOrderCreated(OrderCreatedEvent event) {
        logger.info("Inventory updated for item {} with quantity {} for order {}",
                event.getItem(), event.getQuantity(), event.getOrderId());
    }
}
