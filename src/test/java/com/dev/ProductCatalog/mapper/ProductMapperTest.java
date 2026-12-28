package com.dev.ProductCatalog.mapper;

import com.dev.ProductCatalog.dto.ProductDto;
import com.dev.ProductCatalog.mappers.ProductMapper;
import com.dev.ProductCatalog.model.Category;
import com.dev.ProductCatalog.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

public class ProductMapperTest {

    private ProductMapper productMapper = new ProductMapper();

    @BeforeEach
    public void setUp() {
        productMapper = new ProductMapper();
    }

    @Test
    public void testWhenValidEntity_ThenReturnDto() {
        // Implement test logic here

        Product product = new Product();
        product.setId(1L);
        product.setName("Test Product");
        product.setDescription("This is a test product.");
        product.setPrice(new BigDecimal("19.99"));
        product.setImageUrl("http://example.com/image.jpg");
        product.setCategory(new Category(12L, "This is a test category."));

        // Convert entity to DTO
        ProductDto productDto = productMapper.toDto(product);

        // Assertions to verify the mapping
        assert productDto.getId().equals(product.getId());
        assert productDto.getName().equals(product.getName());
        assert productDto.getDescription().equals(product.getDescription());
        assert productDto.getPrice().equals(product.getPrice());
        assert productDto.getImageUrl().equals(product.getImageUrl());
    }
}
