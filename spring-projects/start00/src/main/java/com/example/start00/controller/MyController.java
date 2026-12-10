package com.example.start00.controller;

import com.example.start00.dto.HumanDto;
import org.springframework.cglib.core.Local;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class MyController {
    @GetMapping("/model00")
    public String hello(Model model) {
        model.addAttribute("message", "String boot에서 보낸 메시지");
        return "model00";
    }

    @GetMapping("/model1")
    public String model1(Model model) {
        model.addAttribute("key", "value=model1");
        return "model1";
    }

    @GetMapping("/model2")
    public ModelAndView model2(Model model) {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.addObject("key", "value=model2");
        modelAndView.setViewName("model2");
        return modelAndView;
    }

    @GetMapping("/model3")
    public String model3(Model model) {
        Map<String, String> rMap = new HashMap<>();
        rMap.put("key1", "홍길동");
        rMap.put("key2", "21");
        rMap.put("key3", "서울");
        model.addAttribute("mapData", rMap);

        HumanDto humanDto = new HumanDto();
        humanDto.setName("아무개");
        humanDto.setHeight(184.4);
        humanDto.setAge(18);
        humanDto.setBirthday(LocalDateTime.of(1993, 7, 21, 10, 30));
        model.addAttribute("humanDto", humanDto);

        model.addAttribute("message", "success");
        model.addAttribute("titleStr", "<h1>제목</h1>");

        return "model3";
    }

    @GetMapping("model4")
    public String thymeleafControl(Model model) {
        model.addAttribute("title", "이 문자열은 제목");
        model.addAttribute("age", 20);

        List<HumanDto> list = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            HumanDto dto = new HumanDto();
            dto.setName("이름" + i);
            dto.setAge(25 + i);
            dto.setHeight(170 + i);
            dto.setBirthday(LocalDateTime.of(1993, 7, 21, 10, 30).plusYears(i));
            list.add(dto);
        }
        model.addAttribute("list", list);

        return "model4";
    }

    @GetMapping("model5")
    public String noneDtoSend(
            @RequestParam("name") String name,
            @RequestParam("age") long age,
            @RequestParam("height") double height,
            @RequestParam("birthday") @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
            LocalDateTime birthday,
            Model model) {

        System.out.println("name : " + name);
        System.out.println("age : " + age);

        model.addAttribute("result", "none dto send OK");
        return "model5";
    }

    @GetMapping("model6")
    public String dtoSend(@ModelAttribute HumanDto humanDto, Model model){
        System.out.println("name : " + humanDto.getName());

        model.addAttribute("result","dto send OK");
        return "model6";
    }

    @GetMapping("model7")
    public String model7(Model model){
        model.addAttribute("str","control1");
        model.addAttribute("age",20);

        List<HumanDto> list = new ArrayList<>();
        for(int i = 0; i < 5; i++){
            HumanDto human = new HumanDto();
            human.setName("이름"+i);
            human.setAge(25+i);
            human.setHeight(170.0+i);
            human.setBirthday(LocalDateTime.of(1993,7,21,10,30,10).plusYears(i));
            list.add(human);
        }
        model.addAttribute("list",list);

        HumanDto human = new HumanDto();
        human.setName("이름");
        human.setAge(25);
        human.setHeight(170.0);
        human.setBirthday(LocalDateTime.of(1993,7,21,10,30,11).plusYears(1));
        return "model7";
    }
}


