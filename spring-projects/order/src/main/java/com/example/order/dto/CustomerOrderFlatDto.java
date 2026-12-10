package com.example.order.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;


@Data
public class CustomerOrderFlatDto {
    //customer 관련
    private Long customerId; //customer_id
    private String name;
    private String email;
    private String phone;
    private LocalDateTime createdAt;

    //order 관련
    private Long orderId; //order_id
    private String orderNumber;
    private BigDecimal totalPrice;
    private String status;
    private LocalDateTime orderedAt;
}
