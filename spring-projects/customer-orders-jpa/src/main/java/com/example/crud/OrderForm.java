package com.example.crud;


import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;
public class OrderForm {
    @NotNull(message="고객을 선택하세요.") private Long customerId;
    @NotBlank(message="주문번호를 입력하세요.") @Size(max=50, message="주문번호는 50자 이하입니다.") private String orderNumber;
    @NotNull(message="금액을 입력하세요.") @DecimalMin(value="0.00", message="금액은 0 이상이어야 합니다.")
    @Digits(integer=10, fraction=2, message="금액은 정수 10자리, 소수 2자리까지 가능합니다.")
    private BigDecimal totalPrice=BigDecimal.ZERO;
    @NotNull(message="상태를 선택하세요.") private OrderStatus status=OrderStatus.PENDING;
    @NotNull(message="주문 일시를 입력하세요.")
    @DateTimeFormat(pattern="yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime orderedAt=LocalDateTime.now().withNano(0);
    public static OrderForm from(PurchaseOrder o) {
        OrderForm f=new OrderForm(); f.customerId=o.getCustomer().getId(); f.orderNumber=o.getOrderNumber();
        f.totalPrice=o.getTotalPrice(); f.status=o.getStatus(); f.orderedAt=o.getOrderedAt(); return f;
    }
    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long value) { this.customerId = value; }
    public String getOrderNumber() { return orderNumber; }
    public void setOrderNumber(String value) { this.orderNumber = value; }
    public BigDecimal getTotalPrice() { return totalPrice; }
    public void setTotalPrice(BigDecimal value) { this.totalPrice = value; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus value) { this.status = value; }
    public LocalDateTime getOrderedAt() { return orderedAt; }
    public void setOrderedAt(LocalDateTime value) { this.orderedAt = value; }
}
