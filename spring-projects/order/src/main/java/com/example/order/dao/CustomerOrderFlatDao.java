package com.example.order.dao;

import com.example.order.dto.CustomerOrderFlatDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface CustomerOrderFlatDao {
    List<CustomerOrderFlatDto> selectAll();

    void insertCustomer(CustomerOrderFlatDto dto);

    List<CustomerOrderFlatDto> selectByCustomerId(Long customerId);

    void updateCustomer(CustomerOrderFlatDto dto);

    void updateOrder(
            @Param("orderId") Long orderId,
            @Param("orderNumber") String orderNumber,
            @Param("totalPrice") BigDecimal totalPrice,
            @Param("status") String status,
            @Param("orderedAt") LocalDateTime orderedAt
    );

    void deleteOrder(Long orderId);

    void insertOrder(
            @Param("customerId") Long customerId,
            @Param("orderNumber") String orderNumber,
            @Param("totalPrice") BigDecimal totalPrice,
            @Param("status") String status,
            @Param("orderedAt") LocalDateTime orderedAt
    );

    void deleteCustomer(Long customerId);
}
