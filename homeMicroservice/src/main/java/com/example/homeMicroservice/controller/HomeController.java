package com.example.homeMicroservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api/v1/home")
public class HomeController {

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/home-micro")
    public String getHome(){
        String txt = restTemplate.getForObject("http://PRODUCTMICROSERVICE/api/v1/product/products", String.class);
        return txt;
    }
}
