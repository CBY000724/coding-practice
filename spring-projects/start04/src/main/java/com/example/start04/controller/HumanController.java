package com.example.start04.controller;

import com.example.start04.dto.HumanDto;
import com.example.start04.service.HumanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;

@Controller
public class HumanController {

    @Autowired
    private HumanService humanService;

    @GetMapping("/test")
    public String humanTest(Model model){
        model.addAttribute("testKey","test작업");
        return "redirect:/home";
    }

    @GetMapping("/home")
    public String humanTest1(Model model){
        model.addAttribute("testKey","test작업");
        return "test";
    }

    @GetMapping("/insert")
    public String humanInsert(){
        return "insert";
    }

    @PostMapping("/insert")
    public String humanInsert(@ModelAttribute HumanDto humanDto){
        System.out.println(humanDto);
        humanService.humanInsert(humanDto);
        return "redirect:/selectAll";
    }

    @GetMapping("/selectAll")
    public String selectAll(Model model){
        ArrayList<HumanDto> dtos=humanService.humanSelectAll();
        model.addAttribute("dtos",dtos);

        for(HumanDto dto:dtos){
            System.out.println(dto);
        }
        return "selectAll";
    }

    @GetMapping(value="/selectName")
    public String selectName(String name,Model model) throws Exception{
        System.out.println("selectName:" + name);
        HumanDto dto = humanService.humanSelectName(name);
        model.addAttribute("dto",dto);
        System.out.println(dto);
        return "selectName";
    }

    @GetMapping(value = "/delete")
    public String humanDelete(int id, RedirectAttributes rttr){
        humanService.humanDelete(id);
        rttr.addFlashAttribute("msg","success");
        return "redirect:selectAll";
    }

    @GetMapping(value = "/update")
    public String update(HumanDto humanDto){
        System.out.println(humanDto);
        return "update";
    }

    @PostMapping(value = "/update")
    public String updateDB(HumanDto humanDto){
        System.out.println(humanDto);
        humanService.humanUpdate(humanDto);
        return "redirect:selectAll";
    }

}
