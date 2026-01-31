package com.redisexample.orderservice.service;

import com.redisexample.orderservice.model.Order;
import com.redisexample.orderservice.model.StockPojo;
import com.redisexample.orderservice.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderRepository repo;
    private final KafkaTemplate<String, StockPojo> kafkaTemplate;

    @Autowired
    public OrderService(OrderRepository repo, KafkaTemplate<String, StockPojo> kafkaTemplate) {
        this.repo = repo;
        this.kafkaTemplate = kafkaTemplate;
    }

    public Order createOrder(long tutorialId, Integer quantity) {
        Order order = new Order();
        order.setTutorialId(tutorialId);
        order.setQuantity(quantity);

        StockPojo stockPojo = StockPojo.builder()
                .tutorialId(tutorialId)
                .quantity(quantity)
                .build();

        sendMessage(stockPojo);

        return repo.save(order);
    }

    private void sendMessage(StockPojo message) {
        kafkaTemplate.send("orderTopic", message);
    }
}
