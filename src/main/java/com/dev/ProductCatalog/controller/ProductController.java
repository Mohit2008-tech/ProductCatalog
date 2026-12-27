package com.dev.ProductCatalog.controller;

import com.dev.ProductCatalog.dto.CategoryDto;
import com.dev.ProductCatalog.dto.ProductDto;
import com.dev.ProductCatalog.dto.ProductPitchDto;
import com.dev.ProductCatalog.model.Product;
import com.dev.ProductCatalog.service.IProductService;
import com.dev.ProductCatalog.service.PitchService;
import com.dev.ProductCatalog.service.StorageProductService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    // @Autowired is field injection - but its not prefered in production - we use construction injection

    // when only one implementation of IProductService is there - we can use IProductService as type - but when multiple implementations are there - we need to use @Qualifier and @primary to specify which implementation to use
    private final StorageProductService stoargeService;
    private final PitchService pitchService;
    private final IProductService supplierService;

    // @Qualifier - name = name of class with first letter small case
    public ProductController(StorageProductService stoargeService, PitchService pitchService,
                             @Qualifier("dummyProductService") IProductService dummyProductService) {
        this.stoargeService = stoargeService;
        this.pitchService = pitchService;
        this.supplierService = dummyProductService;
    }

    // API to get all products
    @GetMapping
    List<Product> getALLProducts() {
        return List.of();
    }

    // response entity means - body + status cody : without this returning only DTO will give 200 always - not a good standard
    @GetMapping("/{id}")
    ResponseEntity<ProductDto> getProductById(@PathVariable("id") Long id) {
        if (id < 0) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        Product product = stoargeService.getProductById(id);
        if (product == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(from(product), HttpStatus.OK);
    }

    @GetMapping("/pitch/{id}")
    public ResponseEntity<ProductPitchDto> generatePitch(@PathVariable Long id) {
        if (id < 0) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        Product product = supplierService.getProductById(id);
        if (product == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        System.out.println("Generating pitch for product: " + product.getName() + " id : " + product.getId() + ", Description: " + product.getDescription() + ", Price: " + product.getPrice() + ", Category: " + product.getCategory().getName());

        ProductPitchDto productPitchDto = new ProductPitchDto();
        productPitchDto.setId(product.getId());
        productPitchDto.setPitch(pitchService.generatePitch(product));
        return new ResponseEntity<>(productPitchDto, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ProductDto> createProduct(@RequestBody ProductDto productDto) {
        Product product = stoargeService.createProduct(productDto);
        return new ResponseEntity<>(from(product), HttpStatus.CREATED);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProductDto> updateProduct(@PathVariable Long id, @RequestBody ProductDto productDto) {
        productDto.setId(id);
        Product updatedProduct = stoargeService.updateProduct(productDto);
        if (updatedProduct == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(from(updatedProduct), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductDto> replaceProduct(@PathVariable Long id, @RequestBody ProductDto productDto) {
        productDto.setId(id);
        Product updatedProduct = stoargeService.replaceProduct(productDto);
        if (updatedProduct == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(from(updatedProduct), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        Product product = stoargeService.getProductById(id);
        if (product == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        Boolean deleted = stoargeService.deleteProduct(id);
        if (deleted) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Doesn't violate SOLID principle
    ProductDto from(Product product) {
        ProductDto productDto = new ProductDto();
        productDto.setId(product.getId());
        productDto.setName(product.getName());
        productDto.setPrice(product.getPrice());
        productDto.setDescription(product.getDescription());
        productDto.setImageUrl(product.getImageUrl());

        CategoryDto categoryDto = new CategoryDto();
        categoryDto.setId(product.getCategory().getId());
        categoryDto.setName(product.getCategory().getName());
        categoryDto.setDescription(product.getCategory().getDescription());
        productDto.setCategory(categoryDto);

        return productDto;
    }

}
