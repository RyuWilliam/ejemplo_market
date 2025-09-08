package com.practica.example_market;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/HolaMundo")
public class Controller {

    @GetMapping("/get")
    public String get(){
        return "Hola Mundo";
    }
}
