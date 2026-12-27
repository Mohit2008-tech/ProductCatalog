package com.dev.ProductCatalog.controller;

import com.dev.ProductCatalog.dto.CategoryDto;
import com.dev.ProductCatalog.dto.ProductDto;
import com.dev.ProductCatalog.dto.ProductPitchDto;
import com.dev.ProductCatalog.model.Product;
import com.dev.ProductCatalog.service.DummyProductService;
import com.dev.ProductCatalog.service.IProductService;
import com.dev.ProductCatalog.service.PitchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    // @Autowired is field injection - but its not prefered in production - we use construction injection
    private IProductService productService;
    private PitchService pitchService;

    public ProductController(IProductService productService, PitchService pitchService) {
        this.productService = productService;
        this.pitchService = pitchService;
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
        Product product = productService.getProductById(id);

        if (product == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(from(product), HttpStatus.OK);
    }

    // Doesn't violate SOLID principle
    ProductDto from(Product product) {
        ProductDto productDto = new ProductDto();
        productDto.setName(product.getName());
        productDto.setPrice(product.getPrice());
        productDto.setDescription(product.getDescription());
        productDto.setId(product.getId());

        CategoryDto categoryDto = new CategoryDto();
        categoryDto.setName(product.getCategory().getName());

        productDto.setCategory(categoryDto);
        return productDto;
    }

    @GetMapping("/pitch/{id}")
    public ResponseEntity<ProductPitchDto> generatePitch(@PathVariable Long id) {
        if (id < 0) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        Product product = productService.getProductById(id);
        if (product == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        System.out.println("Generating pitch for product: " + product.getName() + " id : " + product.getId() + ", Description: " + product.getDescription() + ", Price: " + product.getPrice() + ", Category: " + product.getCategory().getName());

        ProductPitchDto productPitchDto = new ProductPitchDto();
        productPitchDto.setId(product.getId());
        productPitchDto.setPitch(pitchService.generatePitch(product));
        return new ResponseEntity<>(productPitchDto, HttpStatus.OK);
    }

}
