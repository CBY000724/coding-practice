package com.example.order.service;

import com.example.order.dao.OrderDao;
import com.example.order.dto.OrderDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class OrderService {

    @Autowired
    private OrderDao orderDao;

    public void orderInsert(OrderDto orderDto) {
        orderDao.orderInsert(orderDto);
    }

    public ArrayList<OrderDto> orderSelectAll() {
        return orderDao.orderSelectAll();
    }

    public OrderDto orderSelectId(Long id) {
        return orderDao.orderSelectId(id);
    }

    public void orderUpdate(OrderDto orderDto) {
        orderDao.orderUpdate(orderDto);
    }

    public void orderDelete(Long id) {
        orderDao.orderDelete(id);
    }
}