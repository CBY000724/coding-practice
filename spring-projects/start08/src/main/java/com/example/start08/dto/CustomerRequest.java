package com.example.start08.dto;

import com.example.start08.entity.CustomerEntity;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Data
public class CustomerRequest {
    private Long customerId;
    private String name;
    private Integer age;
    private Double height;
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime birthday;

    public CustomerEntity toEntity(){
        CustomerEntity customerEntity=new CustomerEntity();
        customerEntity.setName(this.name);
        customerEntity.setAge(this.age);
        customerEntity.setHeight(this.height);
        customerEntity.setBirthday(this.birthday);
        return customerEntity;
    }
}
