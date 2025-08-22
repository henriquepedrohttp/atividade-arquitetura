package com.senac.atividade.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class mainController {
    @GetMapping("teste")
    public String helloWorld(){
        return "Hello from API";
    }
}
