package com.exemplo.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class helloworldcontroler {

    @GetMapping("/helloworld")
    public String welcome() {
        return "Hello World!";
    }

    @GetMapping("/hello/{nome}")
    public String hello(@PathVariable String nome) {
        return "Olá, " + nome + "! Seja bem-vindo à aplicação Spring Boot!";
    }
}
