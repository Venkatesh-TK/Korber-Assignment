package com.demo.order.service;

import com.demo.order.entity.ProductOrder;
import com.demo.order.reposotory.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.beans.factory.annotation.Value;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class OrderService{

    private final OrderRepository orderRepository;
    private final WebClient webClient;

    @Value("${inventory.url}")
    private String url;

    public Map placeOrder(Long productId, int qty){

        List reserved=webClient.post()
                .uri(url)
                .bodyValue(Map.of("productId",productId,"quantity",qty))
                .retrieve()
                .bodyToMono(List.class)
                .block();

        ProductOrder order =new ProductOrder();
        order.setProductId(productId);
        order.setProductName("Product-"+productId);
        order.setQuantity(qty);
        order.setStatus("PLACED");
        order.setOrderDate(LocalDate.now());
        orderRepository.save(order);

        return Map.of(
                "orderId", order.getOrderId(),
                "reserved", reserved == null ? List.of() : reserved
        );
    }
}
