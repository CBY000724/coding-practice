package com.example.start14.controller.rest;

import com.example.start14.entity.CustomerEntity;
import com.example.start14.service.CustomerJpaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jpa/rest/customer")
public class CustomerJpaRestController {

    @Autowired
    private CustomerJpaService customerService;

    @GetMapping
    public ResponseEntity<List<CustomerEntity>> selectAll(){
        List<CustomerEntity> list = customerService.selectAll();
        return ResponseEntity.ok(list);
    }

    // 2. 상세 조회
    // GET /jpa/rest/customer/{id}
    @GetMapping("/{id}")
    public CustomerEntity getOne(@PathVariable Long id) {
        return customerService.customerSelectOne(id);
    }


    // 3. 등록
    // POST /jpa/rest/customer
    @PostMapping
    public ResponseEntity<CustomerEntity> create(@RequestBody CustomerEntity customerEntity) {
        CustomerEntity returnValue=customerService.customerInsert(customerEntity);
        return ResponseEntity.status(HttpStatus.CREATED).body(customerEntity);
    }

    // 4. 수정
    // PUT /jpa/rest/customer
    @PutMapping
    public ResponseEntity<Void> update(@RequestBody CustomerEntity customerEntity) {
        customerService.customerUpdate(customerEntity);
        return ResponseEntity.ok().build();
    }

    // 5. 삭제
    // DELETE /jpa/rest/customer/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        customerService.customerDelete(id);
        return ResponseEntity.noContent().build();
    }


}
