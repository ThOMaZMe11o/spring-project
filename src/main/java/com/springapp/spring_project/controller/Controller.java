package com.springapp.spring_project.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import com.springapp.spring_project.models.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class Controller {
    @PostMapping("/envio")
    public String envio( @RequestBody Model mod ) {
        int result = mod.getNumber1() + mod.getNumber2();
        return "O resultado é: " + result;
    }

    @GetMapping("/response")
    public String response() {
        return "Hello, World!";
    }
    @GetMapping("/responseModel")
    public Model responseModel() {
        Model mod = new Model();
        mod.setNumber1(100);
        mod.setNumber2(300);
        return mod;
    }
}
