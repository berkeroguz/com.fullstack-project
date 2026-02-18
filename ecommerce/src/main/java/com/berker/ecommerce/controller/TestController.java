package com.berker.ecommerce.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController //Web isteklerini karşılayan sınıf olduğunu belirtir.
public class TestController {

    @GetMapping("/hello")
    public String sayHello(){
        return "Merhaba Berker! Backend dünyasına hoş geldin.";
    }
}
