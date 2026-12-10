package com.example.crud;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import java.math.BigDecimal;
import static org.assertj.core.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;

@SpringBootTest
@AutoConfigureMockMvc
class CrudIntegrationTest {
    @Autowired MockMvc mvc;
    @Autowired CustomerRepository customers;
    @Autowired OrderRepository orders;
    @Autowired CrudService service;
    @BeforeEach void clean() { orders.deleteAll(); customers.deleteAll(); }
    Long customer(String email) {
        CustomerForm f=new CustomerForm(); f.setName("홍길동"); f.setEmail(email); f.setPhone("010-1234-5678");
        return service.saveCustomer(null,f);
    }
    Long order(Long customer) {
        OrderForm f=new OrderForm(); f.setCustomerId(customer); f.setOrderNumber("ORD-001");
        f.setTotalPrice(new BigDecimal("12345.67")); return service.saveOrder(null,f);
    }
    @Test void customerCrudAndTemplates() throws Exception {
        mvc.perform(get("/customers")).andExpect(status().isOk());
        mvc.perform(get("/customers/new")).andExpect(status().isOk());
        mvc.perform(post("/customers").with(csrf()).param("name","김고객").param("email","USER@example.com").param("phone","010"))
            .andExpect(status().is3xxRedirection());
        Customer c=customers.findAll().getFirst(); Long id=c.getId();
        assertThat(c.getEmail()).isEqualTo("user@example.com");
        assertThat(c.getCreatedAt()).isNotNull();
        mvc.perform(get("/customers")).andExpect(status().isOk());
        mvc.perform(get("/customers/"+id)).andExpect(status().isOk());
        mvc.perform(get("/customers/"+id+"/edit")).andExpect(status().isOk());
        mvc.perform(post("/customers/"+id).with(csrf()).param("name","수정고객").param("email","new@example.com"))
            .andExpect(status().is3xxRedirection());
        Customer changed=service.customer(id);
        assertThat(changed.getName()).isEqualTo("수정고객");
        assertThat(changed.getCreatedAt()).isEqualTo(c.getCreatedAt());
        mvc.perform(get("/customers/"+id+"/delete")).andExpect(status().isOk());
        mvc.perform(post("/customers/"+id+"/delete").with(csrf())).andExpect(redirectedUrl("/customers"));
        assertThat(customers.count()).isZero();
    }
    @Test void orderCrudAndRelation() throws Exception {
        Long c=customer("a@b.com"); Long c2=customer("b@b.com");
        mvc.perform(get("/orders")).andExpect(status().isOk());
        mvc.perform(get("/orders/new")).andExpect(status().isOk());
        mvc.perform(post("/orders").with(csrf()).param("customerId",c.toString()).param("orderNumber","A001")
            .param("totalPrice","9999999999.99").param("status","PENDING").param("orderedAt","2026-11-02T12:30:45"))
            .andExpect(status().is3xxRedirection());
        Long id=orders.findAll().getFirst().getId();
        mvc.perform(get("/orders")).andExpect(status().isOk());
        mvc.perform(get("/orders/"+id)).andExpect(status().isOk());
        mvc.perform(get("/orders/"+id+"/edit")).andExpect(status().isOk());
        mvc.perform(get("/customers/"+c)).andExpect(status().isOk());
        mvc.perform(post("/orders/"+id).with(csrf()).param("customerId",c2.toString()).param("orderNumber","A002")
            .param("totalPrice","12.34").param("status","PAID").param("orderedAt","2026-11-01T10:00:00"))
            .andExpect(status().is3xxRedirection());
        PurchaseOrder o=service.order(id);
        assertThat(o.getCustomer().getId()).isEqualTo(c2);
        assertThat(o.getTotalPrice()).isEqualByComparingTo("12.34");
        assertThat(o.getStatus()).isEqualTo(OrderStatus.PAID);
        mvc.perform(get("/orders/"+id+"/delete")).andExpect(status().isOk());
        mvc.perform(post("/orders/"+id+"/delete").with(csrf())).andExpect(redirectedUrl("/orders"));
        assertThat(orders.count()).isZero(); assertThat(customers.count()).isEqualTo(2);
    }
    @Test void duplicateEmailAndOrderNumber() throws Exception {
        Long c=customer("same@example.com"); order(c);
        mvc.perform(post("/customers").with(csrf()).param("name","다른고객").param("email","SAME@example.com"))
            .andExpect(status().isOk()).andExpect(model().attributeHasFieldErrors("form","email"));
        mvc.perform(post("/orders").with(csrf()).param("customerId",c.toString()).param("orderNumber","ORD-001")
            .param("totalPrice","0").param("status","PENDING").param("orderedAt","2026-11-02T00:00:00"))
            .andExpect(status().isOk()).andExpect(model().attributeHasFieldErrors("form","orderNumber"));
        assertThat(customers.count()).isEqualTo(1); assertThat(orders.count()).isEqualTo(1);
    }
    @Test void invalidCustomerAndLength() throws Exception {
        mvc.perform(post("/customers").with(csrf()).param("name"," ").param("email","invalid").param("phone","1".repeat(31)))
            .andExpect(status().isOk()).andExpect(model().attributeHasFieldErrors("form","name","email","phone"));
        assertThat(customers.count()).isZero();
    }
    @Test void invalidMoneyAndNonexistentCustomer() throws Exception {
        for (String amount : new String[]{"-1","10000000000","1.234","abc"}) {
            mvc.perform(post("/orders").with(csrf()).param("customerId","999999").param("orderNumber","X")
                .param("totalPrice",amount).param("status","PENDING").param("orderedAt","2026-11-02T00:00:00"))
                .andExpect(status().isOk()).andExpect(model().attributeHasFieldErrors("form","totalPrice"));
        }
        mvc.perform(post("/orders").with(csrf()).param("customerId","999999").param("orderNumber","X")
            .param("totalPrice","0").param("status","PENDING").param("orderedAt","2026-11-02T00:00:00"))
            .andExpect(status().isOk()).andExpect(model().attributeHasFieldErrors("form","customerId"));
        assertThat(orders.count()).isZero();
    }
    @Test void invalidDateAndStatus() throws Exception {
        Long c=customer("a@b.com");
        mvc.perform(post("/orders").with(csrf()).param("customerId",c.toString()).param("orderNumber","X")
            .param("totalPrice","0").param("status","UNKNOWN").param("orderedAt","invalid"))
            .andExpect(status().isOk()).andExpect(model().attributeHasFieldErrors("form","status","orderedAt"));
    }
    @Test void restrictCustomerDeletionUntilOrdersRemoved() throws Exception {
        Long c=customer("a@b.com"); Long o=order(c);
        mvc.perform(post("/customers/"+c+"/delete").with(csrf()))
            .andExpect(redirectedUrl("/customers/"+c)).andExpect(flash().attributeExists("error"));
        assertThat(customers.existsById(c)).isTrue(); assertThat(orders.existsById(o)).isTrue();
        service.deleteOrder(o); service.deleteCustomer(c); assertThat(customers.count()).isZero();
    }
    @Test void missingRecordsAndCsrf() throws Exception {
        mvc.perform(get("/customers/999999")).andExpect(status().isNotFound());
        mvc.perform(get("/orders/999999/edit")).andExpect(status().isNotFound());
        mvc.perform(post("/customers").param("name","공격").param("email","x@y.com")).andExpect(status().isForbidden());
        assertThat(customers.count()).isZero();
    }
    @Test void unchangedUniqueFieldsCanBeSaved() throws Exception {
        Long c=customer("a@b.com"); Long o=order(c);
        service.saveCustomer(c,CustomerForm.from(service.customer(c)));
        service.saveOrder(o,OrderForm.from(service.order(o)));
        assertThat(orders.count()).isEqualTo(1);
    }
}
