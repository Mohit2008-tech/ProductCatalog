package com.dev.ProductCatalog.service;

import com.dev.ProductCatalog.dto.CategoryDto;
import com.dev.ProductCatalog.dto.ProductDto;
import com.dev.ProductCatalog.model.Category;
import com.dev.ProductCatalog.model.Product;
import com.dev.ProductCatalog.model.enums.State;
import com.dev.ProductCatalog.repository.CategoryRepository;
import com.dev.ProductCatalog.repository.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Primary
@Service
@Slf4j
public class StorageProductService implements IProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public StorageProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }
    @Override
    public Product getProductById(Long id) {
        log.info("Fetching product with id: {}", id);
        return productRepository.findByIdAndState(id, State.ACTIVE).orElse(null);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    public Product createProduct(ProductDto productDto){

        Product product = from(productDto);
        product.setCategory(findOrCreateCategory(product.getCategory()));
        product.setCreatedAt(new Date());
        product.setLastUpdatedAt(new Date());
        product.setState(State.ACTIVE);

        // Cascading will automatically save the category if it's new
        return productRepository.save(product);
    }

    public Boolean deleteProduct(Long id) {
        Product product = productRepository.findByIdAndState(id, State.ACTIVE).orElse(null);
        if (product == null) {
            return false;
        }
        product.setState(State.INACTIVE);
        product.setLastUpdatedAt(new Date());
        productRepository.save(product);
        return true;
    }

    private Category findOrCreateCategory(Category category){
        if(category == null) return null;

        Optional<Category> existing = categoryRepository.findByName(category.getName());
        if(existing.isPresent()){
            return existing.get();
        } else {
            Date now = new Date();
            ;
            category.setId(null);
            category.setCreatedAt(now);
            category.setLastUpdatedAt(now);
            category.setState(State.ACTIVE);
            return category;
        }
    }
    Product from(ProductDto productDto){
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
