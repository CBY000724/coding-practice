package com.example.orderjpa.service;

import com.example.orderjpa.entity.CustomerEntity;
import com.example.orderjpa.entity.OrderEntity;
import com.example.orderjpa.repository.CustomerEntityRepository;
import com.example.orderjpa.repository.OrderEntityRepository;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerJoinService {

    @Autowired
    private CustomerEntityRepository customerRepository;

    @Autowired
    private OrderEntityRepository orderRepository;

    @Transactional(readOnly = true)
    public List<CustomerEntity> getAllCustomers() {
        return customerRepository.findAll();
    }

    @Transactional
    public CustomerEntity saveCustomer(CustomerEntity customer) {
        if(customer.getOrders() != null){
            for(OrderEntity order : customer.getOrders()){
                order.setCustomer(customer);
            }
        }
        return customerRepository.save(customer);
    }

    @Transactional
    public Optional<CustomerEntity> getCustomerById(Long id) {
        return customerRepository.findById(id);
    }

    @Transactional
    public void deleteCustomer(Long id) {
        customerRepository.deleteById(id);
    }

    public Long deleteOrder(Long orderId) {
        OrderEntity order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid hobby Id:" + orderId));
        Long customerId = order.getCustomer().getCustomerId();
        orderRepository.delete(order);
        return customerId;
    }
}
