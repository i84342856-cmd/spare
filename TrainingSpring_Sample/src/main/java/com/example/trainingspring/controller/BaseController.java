package com.example.trainingspring.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.trainingspring.entity.Person;

@Controller
public class BaseController{
private final 
    @GetMapping("/")
    public String home(@ModelAttribute Person person) {
      return "form";
    }
 
    
    @PostMapping("/form")
    public String result(@Validated
    		@ModelAttribute Person person,
    		BindingResult result) {
    	if(result.hasErrors()) {
    		return "form";
    	}
    	return "result";
    }

    @PostMapping("/result")
    public String result(@RequestParam String msg1,
                          @RequestParam String msg2,
                          @RequestParam String msg3, Model model){
        model.addAttribute("message1",msg1);
        model.addAttribute("message2",msg2);
        model.addAttribute("message3",msg3);
        return "result";
    }
    
    @PostMapping("/result2")
    public String result(@RequestParam String msg1,Model model){
        model.addAttribute("message2","result2です。");
        return "result2";
    }

    @PostMapping("/result3")
    public String result2(@RequestParam String msg1,Model model){
        model.addAttribute("message3","result3です。");
        return "result3";
    }
}