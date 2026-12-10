package com.example.orderjpa.service;

import com.example.orderjpa.dto.OrderRequest;
import com.example.orderjpa.entity.CustomerEntity;
import com.example.orderjpa.entity.OrderEntity;
import com.example.orderjpa.repository.CustomerEntityRepository;
import com.example.orderjpa.repository.OrderEntityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class JpaOrderEntityService {

    @Autowired
    private OrderEntityRepository orderEntityRepository;

    @Autowired
    private CustomerEntityRepository customerEntityRepository;

    @Transactional(readOnly = true)
    public List<OrderEntity> selectAll() {
        return orderEntityRepository.findAll();
    }

    @Transactional
    public void orderInsert(OrderRequest request) {
        OrderEntity entity = new OrderEntity();
        CustomerEntity customer = customerEntityRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new IllegalArgumentException("Invalid customer Id:" + request.getCustomerId()));
        entity.setCustomer(customer);
        entity.setOrderNumber(request.getOrderNumber());
        entity.setTotalPrice(request.getTotalPrice());
        entity.setStatus(request.getStatus());
        entity.setOrderedAt(request.getOrderedAt());

        orderEntityRepository.save(entity);

    }

    @Transactional(readOnly = true)
    public Optional<OrderEntity> orderSelectOne(Long orderId) {
        return orderEntityRepository.findById(orderId);
    }

    @Transactional
    public void orderDelete(Long orderId) {
        orderEntityRepository.deleteById(orderId);
    }

    @Transactional
    public void orderUpdate(OrderRequest request) {
        orderEntityRepository.findById(request.getOrderId()).ifPresent(entity -> {
            entity.setOrderNumber(request.getOrderNumber());
            entity.setTotalPrice(request.getTotalPrice());
            entity.setStatus(request.getStatus());
            entity.setOrderedAt(request.getOrderedAt());

            if (request.getCustomerId() != null) {
                CustomerEntity customer = customerEntityRepository.findById(request.getCustomerId())
                        .orElseThrow(() -> new IllegalArgumentException("해당 고객이 존재하지 않습니다 id = " + request.getCustomerId()));
                entity.setCustomer(customer);
            }

            orderEntityRepository.save(entity);
        });

    }
}
