package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.security.Principal;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "redirect:/products";
    }

    @GetMapping("/home")
    @ResponseBody
    public String homeUser(Principal principal) {
        String name = (principal != null) ? principal.getName() : "anonymous";
        return "Hello, " + name;
    }

    @GetMapping("/access-denied")
    public String accessDenied() {
        return "access-denied";
    }
}
