package com.example.crud;


import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity
@Table(name="orders")
public class PurchaseOrder {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @JoinColumn(name="customer_id", nullable=false)
    private Customer customer;
    @Column(name="order_number", nullable=false, unique=true, length=50) private String orderNumber;
    @Column(name="total_price", nullable=false, precision=12, scale=2, columnDefinition="decimal(12,2) default 0")
    private BigDecimal totalPrice=BigDecimal.ZERO;
    @Enumerated(EnumType.STRING)
    @Column(nullable=false, length=20, columnDefinition="varchar(20) default 'PENDING'")
    private OrderStatus status=OrderStatus.PENDING;
    @Column(name="ordered_at", columnDefinition="timestamp default current_timestamp")
    private LocalDateTime orderedAt;
    @PrePersist void timestamp() { if (orderedAt == null) orderedAt=LocalDateTime.now().withNano(0); }
    public Long getId() { return id; }
    public void setId(Long value) { this.id = value; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer value) { this.customer = value; }
    public String getOrderNumber() { return orderNumber; }
    public void setOrderNumber(String value) { this.orderNumber = value; }
    public BigDecimal getTotalPrice() { return totalPrice; }
    public void setTotalPrice(BigDecimal value) { this.totalPrice = value; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus value) { this.status = value; }
    public LocalDateTime getOrderedAt() { return orderedAt; }
    public void setOrderedAt(LocalDateTime value) { this.orderedAt = value; }
}
