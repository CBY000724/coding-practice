package com.example.order.controller;

import com.example.order.dao.CustomerOrderFlatDao;
import com.example.order.dto.CustomerOrderFlatDto;
import com.example.order.service.CustomerOrderFlatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/customerOrderFlat")
public class CustomerOrderFlatController {

    @Autowired
    private CustomerOrderFlatService customerOrderFlatService;

    @GetMapping("/list")
    public String list(Model model){
        // 조인한 결과를 DB에서 가지고 온다.
        List<CustomerOrderFlatDto> list = customerOrderFlatService.getAllData();
        System.out.println(list);

        // 가지고온 데이터를 model에 담는다.
        model.addAttribute("list", list);
        return "customerOrderFlat/list";
    }

    @GetMapping("/addCustomer")
    public String addCustomerForm(){
        return "customerOrderFlat/addCustomerForm";
    }

    @PostMapping("/addCustomer")
    public String addCustomer(CustomerOrderFlatDto dto){
        customerOrderFlatService.createCustomer(dto);
        return "redirect:/customerOrderFlat/list";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable("id") Long id,Model model){
        List<CustomerOrderFlatDto> customerData=customerOrderFlatService.getDataByCustomerId(id);
        model.addAttribute("customerData",customerData);
        System.out.println(customerData);

        if (!customerData.isEmpty()) {
            model.addAttribute("customer", customerData.get(0));
        } else {
            CustomerOrderFlatDto newDto = new CustomerOrderFlatDto();
            newDto.setCustomerId(id);
            model.addAttribute("customer",newDto);
        }

        return "customerOrderFlat/editForm";
    }

    @PostMapping("editCustomer")
    public String editCustomer(CustomerOrderFlatDto dto){
        customerOrderFlatService.updateCustomer(dto);
        return "redirect:/customerOrderFlat/edit/"+dto.getCustomerId();
    }

    @PostMapping("/updateOrder")
    public String updateOrder(
            @RequestParam("orderId") Long orderId,
            @RequestParam("orderNumber") String orderNumber,
            @RequestParam("totalPrice") BigDecimal totalPrice,
            @RequestParam("status") String status,
            @RequestParam(value = "orderedAt", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime orderedAt,
            @RequestParam("customerId") Long customerId) {

            customerOrderFlatService.updateOrder(orderId,orderNumber,totalPrice,status,orderedAt);

        return "redirect:/customerOrderFlat/edit/"+customerId;
    }

    @PostMapping("/delete/{id}")
    public String deleteOrder(@PathVariable("id") Long id) {

        customerOrderFlatService.deleteOrder(id);

        return "redirect:/customerOrderFlat/list";
    }

    @PostMapping("/addOrder")
    public String addOrder(
            @RequestParam("orderNumber") String orderNumber,
            @RequestParam("totalPrice") BigDecimal totalPrice,
            @RequestParam("status") String status,
            @RequestParam(value = "orderedAt", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime orderedAt,
            @RequestParam("customerId") Long customerId){
        customerOrderFlatService.addOrder(customerId, orderNumber, totalPrice, status, orderedAt);

        return "redirect:/customerOrderFlat/edit/" + customerId;
    }

    @PostMapping("/deleteCustomer/{id}")
    public String deleteCustomer(@PathVariable("id")Long id){
        customerOrderFlatService.deleteCustomerAndOrder(id);
        return "redirect:/customerOrderFlat/list";
    }

}
