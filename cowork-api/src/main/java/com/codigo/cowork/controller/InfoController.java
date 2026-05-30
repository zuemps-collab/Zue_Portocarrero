package com.codigo.cowork.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class InfoController {
    @GetMapping("/info")
    String info() {
       return "APP: Cowork Version: 1.0.0 Autor: Zué Portocarrero";
    }
}
