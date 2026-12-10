package com.example.orderjpa.service;

import com.example.orderjpa.dto.CustomerRequest;
import com.example.orderjpa.entity.CustomerEntity;
import com.example.orderjpa.repository.CustomerEntityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JpaCustomerEntityService {

    @Autowired
    private CustomerEntityRepository customerEntityRepository;

    public List<CustomerEntity> selectAll(){
        return customerEntityRepository.findAll();
    }
    public CustomerEntity customerInsert(CustomerRequest request) {
        CustomerEntity customer = request.toEntity();
        CustomerEntity result = customerEntityRepository.save(customer);
        return result;
    }

    public void customerDelete(Long customerId) {
        customerEntityRepository.deleteById(customerId);
    }

    public Optional<CustomerEntity> customerSelectOne(Long customerId) {
        return customerEntityRepository.findById(customerId);
    }

    public void customerUpdate(CustomerRequest request) {
        CustomerEntity customerEntity = customerEntityRepository.findById(request.getCustomerId())
                .orElseThrow(()-> new IllegalArgumentException("해당 고객이 존재하지 않습니다 id = "+request.getCustomerId()));
        customerEntity.setName(request.getName());
        customerEntity.setEmail(request.getEmail());
        customerEntity.setPhone(request.getPhone());
        customerEntity.setCreatedAt(request.getCreatedAt());

        customerEntityRepository.save(customerEntity);
    }
}
