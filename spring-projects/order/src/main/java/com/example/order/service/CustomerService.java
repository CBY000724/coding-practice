package com.example.order.service;

import com.example.order.dao.CustomerDao;
import com.example.order.dto.CustomerDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CustomerService {
    @Autowired
    private CustomerDao customerDao;

    public void customerInsert(CustomerDto customerDto){
        customerDao.customerInsert(customerDto);
    }

    public ArrayList<CustomerDto> customerSelectAll(){
        return customerDao.customerSelectAll();
    }

    public CustomerDto customerSelectName(String name){
        return customerDao.customerSelectName(name);
    }

    public void customerUpdate(CustomerDto customerDto){
        customerDao.customerUpdate(customerDto);
    }

    public void customerDelete(int id){
        customerDao.customerDelete(id);
    }

    public CustomerDto customerSelectId(int id) {
        return customerDao.customerSelectId(id);
    }
}
