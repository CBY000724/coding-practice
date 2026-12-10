package com.example.start08.service;

import com.example.start08.dto.CustomerRequest;
import com.example.start08.entity.CustomerEntity;
import com.example.start08.repository.CustomerEntityRepository;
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

    public CustomerEntity customerInsert(CustomerRequest request){
        CustomerEntity customer = request.toEntity();
        CustomerEntity result = customerEntityRepository.save(customer);
        return result;
    }

    public void customerDelete(Long id){
        customerEntityRepository.deleteById(id);
    }

    public Optional<CustomerEntity> customerSelectOne(Long id){
        return customerEntityRepository.findById(id);
    }

    public void customerUpdate(CustomerRequest request) {
//        CustomerEntity customerEntity = request.toEntity();
//        customerEntity.setCustomerId(request.getCustomerId());

        CustomerEntity customerEntity = customerEntityRepository.findById(request.getCustomerId())
                        .orElseThrow(()->new IllegalArgumentException("해당 고객이 존재하지 않습니다 id = "+request.getCustomerId()));
        customerEntity.setName(request.getName());
        customerEntity.setAge(request.getAge());
        customerEntity.setHeight(request.getHeight());
        customerEntity.setBirthday(request.getBirthday());

        customerEntityRepository.save(customerEntity);
    }
}
