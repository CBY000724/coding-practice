package com.example.crud;


import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.dao.DataIntegrityViolationException;
@Controller
@RequestMapping("/orders")
public class OrderController {
    private final CrudService service;
    public OrderController(CrudService service) { this.service=service; }

    @ModelAttribute("customers") public java.util.List<Customer> customers() { return service.customers(); }
    @ModelAttribute("statuses") public OrderStatus[] statuses() { return OrderStatus.values(); }

    @GetMapping public String list(Model model) { model.addAttribute("items",service.orders()); return "orders/list"; }
    @GetMapping("/{id}") public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("item",service.order(id));  return "orders/detail";
    }
    @GetMapping("/new") public String create(Model model) { model.addAttribute("form",new OrderForm()); return "orders/form"; }
    @GetMapping("/{id}/edit") public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("form",OrderForm.from(service.order(id))); model.addAttribute("id",id); return "orders/form";
    }
    @PostMapping public String insert(@Valid @ModelAttribute("form") OrderForm form, BindingResult errors, Model model, RedirectAttributes flash) {
        return save(null,form,errors,model,flash);
    }
    @PostMapping("/{id}") public String update(@PathVariable Long id, @Valid @ModelAttribute("form") OrderForm form, BindingResult errors, Model model, RedirectAttributes flash) {
        service.order(id); return save(id,form,errors,model,flash);
    }
    private String save(Long id, OrderForm form, BindingResult errors, Model model, RedirectAttributes flash) {
        model.addAttribute("id",id);
        if (errors.hasErrors()) return "orders/form";
        try { Long saved=service.saveOrder(id,form); flash.addFlashAttribute("message","주문 정보가 저장되었습니다."); return "redirect:/orders/"+saved; }
        catch (FieldConflict ex) { errors.rejectValue(ex.getField(),"conflict",ex.getMessage()); }
        catch (DataIntegrityViolationException ex) { errors.reject("conflict","동일한 고유값이 등록되었거나 데이터가 변경되었습니다. 값을 확인하세요."); }
        return "orders/form";
    }
    @GetMapping("/{id}/delete") public String confirm(@PathVariable Long id, Model model) { model.addAttribute("item",service.order(id)); return "orders/delete"; }
    @PostMapping("/{id}/delete") public String delete(@PathVariable Long id, RedirectAttributes flash) {
        try { service.deleteOrder(id); flash.addFlashAttribute("message","주문 정보가 삭제되었습니다."); return "redirect:/orders"; }
        catch (FieldConflict ex) { flash.addFlashAttribute("error",ex.getMessage()); }
        catch (DataIntegrityViolationException ex) { flash.addFlashAttribute("error","연결된 데이터가 있어 삭제할 수 없습니다."); }
        return "redirect:/orders/"+id;
    }
}
