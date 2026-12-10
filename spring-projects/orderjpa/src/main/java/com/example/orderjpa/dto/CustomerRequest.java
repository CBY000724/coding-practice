package com.example.orderjpa.dto;

import com.example.orderjpa.entity.CustomerEntity;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Data
public class CustomerRequest {
    private Long customerId;
    private String name;
    private String email;
    private String phone;
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime createdAt;

    public CustomerEntity toEntity(){
        CustomerEntity customerEntity=new CustomerEntity();
        customerEntity.setName(this.name);
        customerEntity.setEmail(this.email);
        customerEntity.setPhone(this.phone);
        customerEntity.setCreatedAt(this.createdAt);
        return customerEntity;

    }
}
