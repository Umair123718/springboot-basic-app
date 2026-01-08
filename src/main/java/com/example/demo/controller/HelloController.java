package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "Spring Boot Project READY ✅";
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello Bhai 🚀";
    }

    @GetMapping("/about")
    public String about() {
        return "Ye mera pehla Spring Boot project hai 😄";
    }
}
