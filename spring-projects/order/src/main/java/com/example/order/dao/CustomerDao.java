package com.example.order.dao;

import com.example.order.dto.CustomerDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.ArrayList;

@Mapper
public interface CustomerDao {
    CustomerDto customerSelectId(int id);
    void customerInsert(CustomerDto customerDto);
    ArrayList<CustomerDto> customerSelectAll();
    CustomerDto customerSelectName(@Param("name") String name);
    void customerUpdate(CustomerDto customerDto);
    void customerDelete(int id);
}
