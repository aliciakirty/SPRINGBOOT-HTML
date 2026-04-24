package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.model.Student;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        Student student = new Student("Alicia", "Computer Science", 18, "Listening to Music");
        model.addAttribute("student", student);
        return "index";
    }
}