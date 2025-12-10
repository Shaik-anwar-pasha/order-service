package com.bookstore.order.dto;

import java.time.LocalDateTime;

public class OrderResponse {
    private Long id;
    private Long bookId;
    private Integer quantity;
    private Double totalPrice;
    private LocalDateTime orderDate;
    private String bookTitle; // optional: title from book-service

    public OrderResponse() {}

    public OrderResponse(Long id, Long bookId, Integer quantity, Double totalPrice,
                         LocalDateTime orderDate, String bookTitle) {
        this.id = id; this.bookId = bookId; this.quantity = quantity;
        this.totalPrice = totalPrice; this.orderDate = orderDate; this.bookTitle = bookTitle;
    }

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getBookId() { return bookId; }
    public void setBookId(Long bookId) { this.bookId = bookId; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public Double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(Double totalPrice) { this.totalPrice = totalPrice; }
    public LocalDateTime getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDateTime orderDate) { this.orderDate = orderDate; }
    public String getBookTitle() { return bookTitle; }
    public void setBookTitle(String bookTitle) { this.bookTitle = bookTitle; }
}
