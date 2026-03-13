package com.sliit.microservices.billingservice;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "spring.kafka.listener.auto-startup=false")
class BillingServiceApplicationTests {

    @Test
    void contextLoads() {
    }
}
