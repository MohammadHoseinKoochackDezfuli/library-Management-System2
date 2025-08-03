package com.example.taghcheiraniancyber.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {
    @GetMapping
    public String index()
    {
        return "index";
    }
    @GetMapping("/allProduct")
    public String allProduct()
    {
        return "allProducts";
    }
    @GetMapping("/product")
    public String product()
    {
        return "product";
    }
    @GetMapping("/productList")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public String productList()
    {
        return "productList";
    }
    @GetMapping("/login")
    public String login()
    {
        return "login";
    }
    @GetMapping("/register")
    public String register() {
        return  "register";
    }
    @GetMapping("/saveProduct")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public String saveProduct()
    {
        return "productSave";
    }
}
