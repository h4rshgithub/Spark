package com.cfs.Product_Service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class ProductController {

    @GetMapping("/order")
     public String placeOrder(){
        return "Hello your order : Iphone is placed";

     }
}
