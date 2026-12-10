package com.example.order.dto;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class OrderDto {
    private Long id;
    private Long customerId;
    private String orderNumber;
    private BigDecimal totalPrice;
    private String status;
    private LocalDateTime orderedAt;

}
