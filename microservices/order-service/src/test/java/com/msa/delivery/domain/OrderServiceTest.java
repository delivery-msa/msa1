package com.msa.delivery.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

public class OrderServiceTest {

    private OrderService orderService;
    private OrderRepository orderRepository;

    @BeforeEach
    public void setup() {
        orderRepository = mock(OrderRepository.class);

        orderService = new OrderService(orderRepository);
    }

    @Test
    public void createOrder() {

        orderService.createOrder(1, 1);

        verify(orderRepository).save(any(Order.class));
    }

}
