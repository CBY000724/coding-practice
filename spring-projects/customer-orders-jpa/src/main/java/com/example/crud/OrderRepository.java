package com.example.crud;


import org.springframework.data.jpa.repository.*;
import java.util.*;
public interface OrderRepository extends JpaRepository<PurchaseOrder,Long> {
    @Override @EntityGraph(attributePaths="customer") List<PurchaseOrder> findAll();
    @Override @EntityGraph(attributePaths="customer") Optional<PurchaseOrder> findById(Long id);
    @EntityGraph(attributePaths="customer") List<PurchaseOrder> findByCustomerIdOrderByIdDesc(Long customerId);
    boolean existsByCustomerId(Long customerId);
    boolean existsByOrderNumber(String orderNumber);
    boolean existsByOrderNumberAndIdNot(String orderNumber, Long id);
}
