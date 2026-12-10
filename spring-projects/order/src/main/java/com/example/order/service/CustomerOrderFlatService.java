package com.example.order.service;

import com.example.order.dao.CustomerOrderFlatDao;
import com.example.order.dto.CustomerOrderFlatDto;
import com.example.order.dto.OrderDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CustomerOrderFlatService {

    @Autowired
    private CustomerOrderFlatDao customerOrderFlatDao;

    public List<CustomerOrderFlatDto> getAllData() {
        //두 테이블 조인한 결과를 리턴한다.
        return customerOrderFlatDao.selectAll();
    }

    public void createCustomer(CustomerOrderFlatDto dto) {
        customerOrderFlatDao.insertCustomer(dto);
    }
    public List<CustomerOrderFlatDto> getDataByCustomerId(Long id){
        return customerOrderFlatDao.selectByCustomerId(id);
    }
    public void updateCustomer(CustomerOrderFlatDto dto){
        customerOrderFlatDao.updateCustomer(dto);
    }

    public void updateOrder(Long orderId, String orderNumber, BigDecimal totalPrice, String status, LocalDateTime orderedAt) {
        customerOrderFlatDao.updateOrder(orderId,orderNumber,totalPrice,status,orderedAt);
    }

    public void deleteOrder(Long orderId) {
        customerOrderFlatDao.deleteOrder(orderId);
    }

    public void addOrder(Long customerId, String orderNumber, BigDecimal totalPrice, String status, LocalDateTime orderedAt) {
        customerOrderFlatDao.insertOrder(  customerId,
                orderNumber,
                totalPrice,
                status,
                orderedAt);
    }

    public void deleteCustomerAndOrder(Long customerId) {
        List<CustomerOrderFlatDto> orders = customerOrderFlatDao.selectByCustomerId(customerId);
        for(CustomerOrderFlatDto dto:orders){
            customerOrderFlatDao.deleteOrder(dto.getOrderId());
        }
        customerOrderFlatDao.deleteCustomer(customerId);
    }
}
