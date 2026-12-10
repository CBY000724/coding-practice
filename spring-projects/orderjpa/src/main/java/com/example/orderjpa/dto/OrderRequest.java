package com.example.orderjpa.dto;

import com.example.orderjpa.entity.OrderEntity;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Data
public class OrderRequest {
    private Long customerId;
    private Long orderId;
    private Long orderNumber;
    private Long totalPrice;
    private String status;
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime orderedAt;

}
