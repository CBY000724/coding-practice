package com.example.order.dao;

import com.example.order.dto.OrderDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.ArrayList;

@Mapper
public interface OrderDao {
    void orderInsert(OrderDto orderDto);
    ArrayList<OrderDto> orderSelectAll();
    OrderDto orderSelectId(@Param("id") Long id);
    void orderUpdate(OrderDto orderDto);
    void orderDelete(@Param("id") Long id);
}
