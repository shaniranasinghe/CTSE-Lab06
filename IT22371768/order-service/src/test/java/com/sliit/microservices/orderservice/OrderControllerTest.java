package com.sliit.microservices.orderservice;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sliit.microservices.orderservice.controller.OrderController;
import com.sliit.microservices.orderservice.dto.OrderRequest;
import com.sliit.microservices.orderservice.service.OrderProcessingService;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.doNothing;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(OrderController.class)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private OrderProcessingService orderProcessingService;

    @Test
    void shouldCreateOrderAndReturnSuccessMessage() throws Exception {
        OrderRequest request = new OrderRequest("ORD-1001", "Laptop", 1);
        doNothing().when(orderProcessingService).processOrder(ArgumentMatchers.any(OrderRequest.class));

        mockMvc.perform(post("/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(content().string("Order Created & Event Published"));
    }
}
