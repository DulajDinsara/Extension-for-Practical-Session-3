package com.example.greeting;

import org.springframework.web.bind.annotation.*;

@RestController
public class GreetingController {

    @GetMapping("/greet")
    public String greet() {
        return "Welcome to Spring Boot!";
    }

    @GetMapping("/greet/{name}")
    public String greetByName(
            @PathVariable String name,
            @RequestParam(required = false) String message) {

        if (message != null) {
            return "Hello " + name + "! " + message;
        }
        return "Hello " + name + "! Welcome to Spring Boot!";
    }
}