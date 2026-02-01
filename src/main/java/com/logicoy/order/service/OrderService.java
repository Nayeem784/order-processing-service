package com.logicoy.order.service;

import com.logicoy.order.exception.InvalidOrderStateException;
import com.logicoy.order.exception.OrderNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class OrderService {

    private static final Logger logger =
            LoggerFactory.getLogger(OrderService.class);

    // Simulated in-memory store (enough for assignment)
    private final Map<Long, String> orderStore = new HashMap<>();

    public void createOrder(Long orderId) {
        orderStore.put(orderId, "CREATED");

        // INFO: business milestone
        logger.info("Order created successfully with orderId={}", orderId);
    }

    public void updateOrderStatus(Long orderId, String newStatus) {

        String currentStatus = orderStore.get(orderId);

        if (currentStatus == null) {
            throw new OrderNotFoundException(orderId);
        }

        if (!"CREATED".equals(currentStatus)) {
            // WARN: validation / business rule failure
            logger.warn(
                "Invalid order state transition. orderId={}, currentStatus={}",
                orderId,
                currentStatus
            );
            throw new InvalidOrderStateException(
                "Order cannot be updated from state " + currentStatus
            );
        }

        orderStore.put(orderId, newStatus);
    }
}
