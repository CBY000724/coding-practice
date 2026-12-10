package com.example.orderjpa.controller;


import com.example.orderjpa.entity.CustomerEntity;
import com.example.orderjpa.service.CustomerJoinService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/customerJoin")
public class CustomerJoinController {

    @Autowired
    private CustomerJoinService customerJoinService;

    @GetMapping("/list")
    public String listCustomers(Model model){
        model.addAttribute("customers",customerJoinService.getAllCustomers());
        return "customerJoin/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model){
        model.addAttribute("customer", new CustomerEntity());
        return "customerJoin/form";
    }

    @PostMapping("/add")
    public String addCustomer(@ModelAttribute CustomerEntity customer){
        customerJoinService.saveCustomer(customer);
        return "redirect:/customerJoin/list";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model){
        CustomerEntity customer = customerJoinService.getCustomerById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid customer Id:" + id));
        model.addAttribute("customer",customer);
        return "customerJoin/form";
    }

    @PostMapping("/edit")
    public String updateCustomer(@ModelAttribute CustomerEntity customer){
        customerJoinService.saveCustomer(customer);
        return "redirect:/customerJoin/list";
    }

    @GetMapping("/delete/{id}")
    public String deleteCustomer(@PathVariable("id") Long id){
        customerJoinService.deleteCustomer(id);
        return "redirect:/customerJoin/list";
    }

    @GetMapping("/detail/{id}")
    public String showCustomerDetail(@PathVariable("id") Long id, Model model){
        CustomerEntity customer = customerJoinService.getCustomerById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid customer Id:" + id));
        model.addAttribute("customer",customer);
        return "customerJoin/detail";
    }

    @GetMapping("/deleteOrder/{orderId}")
    public String deleteOrder(@PathVariable("orderId") Long orderId, RedirectAttributes redirectAttributes){
        Long customerId = customerJoinService.deleteOrder(orderId);
        redirectAttributes.addFlashAttribute("id",customerId);
        return "redirect:/customerJoin/detail/{id}";
    }

    @GetMapping("/deleteOrderFromList/{orderId}")
    public String deleteOrderFromList(@PathVariable("orderId") Long orderId){
        customerJoinService.deleteOrder(orderId);
        return "redirect:/customerJoin/list";
    }



}
