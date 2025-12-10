package com.bookstore.order.service;

import com.bookstore.order.dto.OrderRequest;
import com.bookstore.order.dto.OrderResponse;
import java.util.List;

public interface OrderService {
    OrderResponse placeOrder(OrderRequest req);
    List<OrderResponse> getAllOrders();
    OrderResponse getOrderById(Long id);
    boolean deleteOrder(Long id);
}
