
package com.example.order.controller;

import com.example.order.dto.OrderDto;
import com.example.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;

@Controller
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/order/insert")
    public String orderInsert() {
        return "order/insert";
    }

    @PostMapping("/order/insert")
    public String orderInsert(@ModelAttribute OrderDto orderDto) {
        System.out.println(orderDto);
        orderService.orderInsert(orderDto);
        return "redirect:/order/selectAll";
    }

    @GetMapping("/order/selectAll")
    public String orderSelectAll(Model model) {
        ArrayList<OrderDto> dtos = orderService.orderSelectAll();
        model.addAttribute("dtos", dtos);
        return "order/selectAll";
    }

    @GetMapping("/order/selectId")
    public String orderSelectId(@RequestParam("id") Long id, Model model) {
        OrderDto dto = orderService.orderSelectId(id);
        model.addAttribute("dto", dto);
        return "order/selectId";
    }

    @GetMapping("/order/update")
    public String orderUpdate(@RequestParam("id") Long id, Model model) {
        OrderDto orderDto = orderService.orderSelectId(id);
        model.addAttribute("orderDto", orderDto);
        return "order/update";
    }

    @PostMapping("/order/update")
    public String orderUpdateDB(@ModelAttribute OrderDto orderDto) {
        orderService.orderUpdate(orderDto);
        return "redirect:/order/selectAll";
    }

    @GetMapping("/order/delete")
    public String orderDelete(@RequestParam("id") Long id, RedirectAttributes rttr) {
        orderService.orderDelete(id);
        rttr.addFlashAttribute("msg", "success");
        return "redirect:/order/selectAll";
    }
}
