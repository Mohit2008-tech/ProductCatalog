package com.dev.ProductCatalog.controller;

import com.dev.ProductCatalog.service.ProductImportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/internal/products")
public class InternalController {

    private final ProductImportService productImportService;

    public InternalController(ProductImportService productImportService) {
        this.productImportService = productImportService;
    }

    @PostMapping("/import")
    public ResponseEntity<String> importProducts() {
        int count = productImportService.importProducts();
        return ResponseEntity.ok("Imported " + count + " products.");
    }
}
