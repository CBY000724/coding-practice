package com.example.crud;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Sort;
import java.util.*;
@Service
@Transactional(readOnly=true)
public class CrudService {
    private final CustomerRepository customers;
    private final OrderRepository orders;
    public CrudService(CustomerRepository customers, OrderRepository orders) { this.customers=customers; this.orders=orders; }
    public List<Customer> customers() { return customers.findAll(Sort.by(Sort.Direction.DESC,"id")); }
    public Customer customer(Long id) { return customers.findById(id).orElseThrow(MissingRecord::new); }
    public List<PurchaseOrder> orders() { return orders.findAll().stream().sorted(Comparator.comparing(PurchaseOrder::getId).reversed()).toList(); }
    public List<PurchaseOrder> customerOrders(Long id) { return orders.findByCustomerIdOrderByIdDesc(id); }
    public PurchaseOrder order(Long id) { return orders.findById(id).orElseThrow(MissingRecord::new); }
    @Transactional public Long saveCustomer(Long id, CustomerForm f) {
        String email=f.getEmail().strip().toLowerCase(Locale.ROOT);
        if (id==null ? customers.existsByEmailIgnoreCase(email) : customers.existsByEmailIgnoreCaseAndIdNot(email,id))
            throw new FieldConflict("email","이미 등록된 이메일입니다.");
        Customer c=id==null ? new Customer() : customer(id);
        c.setName(f.getName().strip()); c.setEmail(email); c.setPhone(f.getPhone()==null ? null : f.getPhone().strip());
        return customers.saveAndFlush(c).getId();
    }
    @Transactional public Long saveOrder(Long id, OrderForm f) {
        String number=f.getOrderNumber().strip();
        if (id==null ? orders.existsByOrderNumber(number) : orders.existsByOrderNumberAndIdNot(number,id))
            throw new FieldConflict("orderNumber","이미 등록된 주문번호입니다.");
        // 고객 삭제와 주문 등록이 겹쳐도 관계가 깨지지 않도록 고객 행을 잠근다.
        Customer customer=customers.findForUpdate(f.getCustomerId()).orElseThrow(() -> new FieldConflict("customerId","존재하지 않는 고객입니다."));
        PurchaseOrder o=id==null ? new PurchaseOrder() : order(id);
        o.setCustomer(customer); o.setOrderNumber(number); o.setTotalPrice(f.getTotalPrice());
        o.setStatus(f.getStatus()); o.setOrderedAt(f.getOrderedAt().withNano(0));
        return orders.saveAndFlush(o).getId();
    }
    @Transactional public void deleteCustomer(Long id) {
        Customer c=customers.findForUpdate(id).orElseThrow(MissingRecord::new);
        if (orders.existsByCustomerId(id)) throw new FieldConflict("customer","주문이 있는 고객은 삭제할 수 없습니다. 주문을 먼저 삭제하세요.");
        customers.delete(c); customers.flush();
    }
    @Transactional public void deleteOrder(Long id) { orders.delete(order(id)); orders.flush(); }
}
