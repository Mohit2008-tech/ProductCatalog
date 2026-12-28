package com.dev.ProductCatalog.controller;

import com.dev.ProductCatalog.service.ICategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/categories")
public class CategoryController {


    private ICategoryService categoryService;
    CategoryController (ICategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/{categoryName}")
    public ResponseEntity<BigDecimal> getAvgPriceByCategory(@PathVariable String categoryName) {
        // Implement the logic to get average price by category

        BigDecimal avgPrice = categoryService.getAvgPriceByCategory(categoryName);
        return ResponseEntity.ok(avgPrice);
    }

}
