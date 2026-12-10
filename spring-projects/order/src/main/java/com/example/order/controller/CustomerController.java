package com.example.order.controller;

import com.example.order.dto.CustomerDto;
import com.example.order.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;

@Controller
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @GetMapping("/customer/insert")
    public String customerInsert(){
        return "customer/insert";
    }

    @PostMapping("/customer/insert")
    public String customerInsert(@ModelAttribute CustomerDto customerDto){
        System.out.println(customerDto);
        customerService.customerInsert(customerDto);
        return "redirect:/customer/insert";
    }

    @GetMapping("/customer/selectAll")
    public String selectAll(Model model){
        ArrayList<CustomerDto> dtos=customerService.customerSelectAll();
        model.addAttribute("dtos",dtos);

        for(CustomerDto dto:dtos){
            System.out.println(dto);
        }
        return "customer/selectAll";
    }

    @GetMapping(value="/customer/selectName")
    public String selectName(String name,Model model) throws Exception{
        System.out.println("selectName:" + name);
        CustomerDto dto = customerService.customerSelectName(name);
        model.addAttribute("dto",dto);
        System.out.println(dto);
        return "customer/selectName";
    }

    @GetMapping(value = "/customer/delete")
    public String customerDelete(int id, RedirectAttributes rttr){
        customerService.customerDelete(id);
        rttr.addFlashAttribute("msg","success");
        return "redirect:/customer/selectAll";
    }

    @GetMapping("/customer/update")
    public String update(int id, Model model) {

        CustomerDto customerDto = customerService.customerSelectId(id);

        model.addAttribute("customerDto", customerDto);

        return "customer/update";
    }

    @PostMapping(value = "/customer/update")
    public String updateDB(CustomerDto customerDto){
        System.out.println(customerDto);
        customerService.customerUpdate(customerDto);
        return "redirect:/customer/selectAll";
    }
}
