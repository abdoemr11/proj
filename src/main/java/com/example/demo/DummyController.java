package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DummyController {

    @GetMapping("/hi")
    public String testControoler() {
        System.out.println("Hitting the endpoint");
        return "Ok\n";
    }
}
