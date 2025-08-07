package com.example.securitydemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {


    @GetMapping("/")
    public String home() {
        return "Hello, secure world!";
    }
    @GetMapping("/public")
    public String publicEndpoint() {
        return "This is a public page.";
    }

}
