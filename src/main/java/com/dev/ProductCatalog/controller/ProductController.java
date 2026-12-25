package com.dev.ProductCatalog.controller;

import com.dev.ProductCatalog.model.Product;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductController {

     // API to get all products
    @GetMapping("/products")
    List<Product> getALLProducts(){
         return List.of();
    }

}
