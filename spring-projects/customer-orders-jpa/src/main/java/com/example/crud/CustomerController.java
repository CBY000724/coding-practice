package com.example.crud;


import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.dao.DataIntegrityViolationException;
@Controller
@RequestMapping("/customers")
public class CustomerController {
    private final CrudService service;
    public CustomerController(CrudService service) { this.service=service; }

    @GetMapping public String list(Model model) { model.addAttribute("items",service.customers()); return "customers/list"; }
    @GetMapping("/{id}") public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("item",service.customer(id)); model.addAttribute("customerOrders",service.customerOrders(id)); return "customers/detail";
    }
    @GetMapping("/new") public String create(Model model) { model.addAttribute("form",new CustomerForm()); return "customers/form"; }
    @GetMapping("/{id}/edit") public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("form",CustomerForm.from(service.customer(id))); model.addAttribute("id",id); return "customers/form";
    }
    @PostMapping public String insert(@Valid @ModelAttribute("form") CustomerForm form, BindingResult errors, Model model, RedirectAttributes flash) {
        return save(null,form,errors,model,flash);
    }
    @PostMapping("/{id}") public String update(@PathVariable Long id, @Valid @ModelAttribute("form") CustomerForm form, BindingResult errors, Model model, RedirectAttributes flash) {
        service.customer(id); return save(id,form,errors,model,flash);
    }
    private String save(Long id, CustomerForm form, BindingResult errors, Model model, RedirectAttributes flash) {
        model.addAttribute("id",id);
        if (errors.hasErrors()) return "customers/form";
        try { Long saved=service.saveCustomer(id,form); flash.addFlashAttribute("message","고객 정보가 저장되었습니다."); return "redirect:/customers/"+saved; }
        catch (FieldConflict ex) { errors.rejectValue(ex.getField(),"conflict",ex.getMessage()); }
        catch (DataIntegrityViolationException ex) { errors.reject("conflict","동일한 고유값이 등록되었거나 데이터가 변경되었습니다. 값을 확인하세요."); }
        return "customers/form";
    }
    @GetMapping("/{id}/delete") public String confirm(@PathVariable Long id, Model model) { model.addAttribute("item",service.customer(id)); return "customers/delete"; }
    @PostMapping("/{id}/delete") public String delete(@PathVariable Long id, RedirectAttributes flash) {
        try { service.deleteCustomer(id); flash.addFlashAttribute("message","고객 정보가 삭제되었습니다."); return "redirect:/customers"; }
        catch (FieldConflict ex) { flash.addFlashAttribute("error",ex.getMessage()); }
        catch (DataIntegrityViolationException ex) { flash.addFlashAttribute("error","연결된 데이터가 있어 삭제할 수 없습니다."); }
        return "redirect:/customers/"+id;
    }
}
