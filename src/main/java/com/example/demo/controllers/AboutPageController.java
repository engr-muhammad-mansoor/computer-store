package com.example.demo.controllers;
import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class AboutPageController {
    @RequestMapping
    public String mainScreen(Model themodel) {
        return "mainscreen";
    }

    @RequestMapping(/"aboutpage")
    public String showAboutPage(Model model){
        model.addAttribute("About Us",){}

}

