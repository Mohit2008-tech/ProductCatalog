package com.dev.ProductCatalog.mappers;

import com.dev.ProductCatalog.dto.CategoryDto;
import com.dev.ProductCatalog.dto.ProductDto;
import com.dev.ProductCatalog.model.Category;
import com.dev.ProductCatalog.model.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {
    // Doesn't violate SOLID principle
    public ProductDto toDto(Product product) {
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
    public Product toEntity(ProductDto productDto) {
        Product product = new Product();
        product.setName(productDto.getName());
        product.setDescription(productDto.getDescription());
        product.setPrice(productDto.getPrice());
        product.setImageUrl(productDto.getImageUrl());
        Category category = new Category(productDto.getCategory().getId(), productDto.getCategory().getName());
        category.setDescription(productDto.getCategory().getDescription());
        product.setCategory(category);
        return product;
    }
}
