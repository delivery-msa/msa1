package com.msa.delivery;

import com.msa.delivery.domain.Order;
import com.msa.delivery.domain.OrderRepository;
import com.msa.delivery.domain.OrderService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
//@Transactional // 이게 있으면 테스트 후에 롤백됨;;
class OrderServiceApplicationTests {

	@Test
	void contextLoads() {
	}

	@Autowired
	private OrderService orderService;

	@Autowired
	private OrderRepository orderRepository;

//	@Test
//	void createOrder() {
//		orderService.createOrder(1L, 1L);
//
//		List<Order> orders = (List<Order>) orderRepository.findAll();
//		System.out.println("orders = " + orders);
//		// 실제로 DB에 insert가 일어남
//	}

	@Test
	void getOrder() {

		List<Order> orders = (List<Order>) orderRepository.findAll();
		System.out.println("orders = " + orders.toString());
	}
}
