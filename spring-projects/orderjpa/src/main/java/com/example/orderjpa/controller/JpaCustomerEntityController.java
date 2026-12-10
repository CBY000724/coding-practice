package com.example.orderjpa.controller;

import com.example.orderjpa.dto.CustomerRequest;
import com.example.orderjpa.entity.CustomerEntity;
import com.example.orderjpa.service.JpaCustomerEntityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/jpa/customer")
public class JpaCustomerEntityController {

    @Autowired
    private JpaCustomerEntityService jpaCustomerEntityService;

    @GetMapping("/insert")
    public String insertForm(){
        return "jpa/customer/insert";
    }

    @PostMapping("/insert")
    public String insert(CustomerRequest request){
        jpaCustomerEntityService.customerInsert(request);
        return "redirect:/jpa/customer/selectAll";
    }

    @GetMapping("/selectAll")
    public String selectAll(Model model){
        model.addAttribute("list",jpaCustomerEntityService.selectAll());
        return "jpa/customer/selectAll";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam("Id")Long Id){
        jpaCustomerEntityService.customerDelete(Id);
        return "redirect:/jpa/customer/selectAll";
    }

    @GetMapping("/selectId")
    public String selectId(@RequestParam("Id")Long Id,Model model){
        jpaCustomerEntityService.customerSelectOne(Id)
                .ifPresent(
                        response->{
                            model.addAttribute("dto",response);
                        });
        return "jpa/customer/selectId";
    }

    @PostMapping("/update")
    public String update(CustomerRequest request){
        jpaCustomerEntityService.customerUpdate(request);

        return "redirect:/jpa/customer/selectAll";
    }
}
