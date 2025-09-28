package org.example.service1.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Service1Controller {
    @Value("${test.value}")
    private Integer testValue;

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Service 1, with value " + testValue;
    }
}
