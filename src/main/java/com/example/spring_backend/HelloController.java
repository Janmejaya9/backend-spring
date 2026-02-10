package com.example.spring_backend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("/")
public class HelloController {

    @GetMapping("greet-meV2")
    public String sayHello() {

        return "Hello";
    }

}
