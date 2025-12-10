package com.bookstore.order.service;

import com.bookstore.order.dto.OrderRequest;
import com.bookstore.order.dto.OrderResponse;
import com.bookstore.order.model.Order;
import com.bookstore.order.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository repo;

    @Autowired
    private RestTemplate restTemplate;

    // endpoint of book-service (change if your port differs)
    private final String BOOK_SERVICE_URL = "http://localhost:8082/books";

    @Override
    public OrderResponse placeOrder(OrderRequest req) {
        // 1) fetch book details from book-service
        String url = BOOK_SERVICE_URL + "/" + req.getBookId();
        // Book response structure we expect (id,title,author,price). Use a map or class
        @SuppressWarnings("unchecked")
        var book = restTemplate.getForObject(url, java.util.Map.class);
        if (book == null || book.get("price") == null) {
            throw new RuntimeException("Book not found in book-service: id " + req.getBookId());
        }
        Double price = Double.valueOf(book.get("price").toString());
        Double total = price * req.getQuantity();
        Order order = new Order(req.getBookId(), req.getQuantity(), total, LocalDateTime.now());
        Order saved = repo.save(order);

        String title = book.get("title") != null ? book.get("title").toString() : null;
        return new OrderResponse(saved.getId(), saved.getBookId(), saved.getQuantity(),
                saved.getTotalPrice(), saved.getOrderDate(), title);
    }

    @Override
    public List<OrderResponse> getAllOrders() {
        List<Order> orders = repo.findAll();
        return orders.stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public OrderResponse getOrderById(Long id) {
        return repo.findById(id).map(this::toResponse).orElse(null);
    }

    @Override
    public boolean deleteOrder(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }

    private OrderResponse toResponse(Order order) {
        // attempt to fetch book title (best-effort, not critical)
        String title = null;
        try {
            @SuppressWarnings("unchecked")
            var book = restTemplate.getForObject(BOOK_SERVICE_URL + "/" + order.getBookId(), java.util.Map.class);
            if (book != null && book.get("title") != null) title = book.get("title").toString();
        } catch (Exception ignored) {}

        return new OrderResponse(order.getId(), order.getBookId(), order.getQuantity(),
                order.getTotalPrice(), order.getOrderDate(), title);
    }
}
