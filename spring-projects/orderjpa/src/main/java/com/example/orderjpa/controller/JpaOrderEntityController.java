package com.example.orderjpa.controller;

import com.example.orderjpa.dto.OrderRequest;
import com.example.orderjpa.service.JpaOrderEntityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/jpa/order")
public class JpaOrderEntityController {

    @Autowired
    private JpaOrderEntityService jpaOrderEntityService;

    @GetMapping("/insert")
    public String insertForm() {
        return "/jpa/order/insert";
    }

    @PostMapping("/insert")
    public String insert(OrderRequest request){
        jpaOrderEntityService.orderInsert(request);
        return "redirect:/jpa/order/selectAll";
    }

    @GetMapping("/selectAll")
    public String selectAll(Model model){
        model.addAttribute("list",jpaOrderEntityService.selectAll());
        return "jpa/order/selectAll";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam("Id") Long Id){
        jpaOrderEntityService.orderDelete(Id);
        return "redirect:/jpa/order/selectAll";
    }

    @GetMapping("/selectId")
    public String selectId(@RequestParam("Id") Long Id,Model model){
        jpaOrderEntityService.orderSelectOne(Id)
                .ifPresent(
                        response->{
                            model.addAttribute("dto",response);
                        });
        return "jpa/order/selectId";
    }

    @PostMapping("/update")
    public String update(OrderRequest request){
        jpaOrderEntityService.orderUpdate(request);
        return "redirect:/jpa/order/selectAll";
    }

}
