package com.example.start14.service;

import com.example.start14.entity.CustomerEntity;
import com.example.start14.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CustomerJpaService {
    @Autowired
    private CustomerRepository customerRepository;

    public List<CustomerEntity> selectAll(){
        return customerRepository.findAll();
    }

    public CustomerEntity customerInsert(CustomerEntity customerEntity) {
        CustomerEntity returnValue = customerRepository.save(customerEntity);
        return returnValue;
    }

    public void customerUpdate(CustomerEntity customerEntity) {
        CustomerEntity returnValue = customerRepository.save(customerEntity);
    }

    public void customerDelete(Long id) {
        customerRepository.deleteById(id);
    }

    public CustomerEntity customerSelectOne(Long id) {
        CustomerEntity customerEntity = customerRepository.findById(id).orElse(null);
        return customerEntity;
    }
}
