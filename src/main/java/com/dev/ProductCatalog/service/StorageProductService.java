package com.dev.ProductCatalog.service;

import com.dev.ProductCatalog.dto.ProductDto;
import com.dev.ProductCatalog.mappers.ProductMapper;
import com.dev.ProductCatalog.model.Category;
import com.dev.ProductCatalog.model.Product;
import com.dev.ProductCatalog.model.enums.State;
import com.dev.ProductCatalog.repository.CategoryRepository;
import com.dev.ProductCatalog.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Primary
@Service
@Slf4j
@RequiredArgsConstructor
public class StorageProductService implements IProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;

//    public StorageProductService(ProductRepository productRepository, CategoryRepository categoryRepository, ProductMapper productMapper) {
//        this.productRepository = productRepository;
//        this.categoryRepository = categoryRepository;
//        this.productMapper = productMapper;
//    }

    @Override
    public Product getProductById(Long id) {
        log.info("Fetching product with id: {}", id);
        return productRepository.findByIdAndState(id, State.ACTIVE).orElse(null);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product createProduct(ProductDto productDto) {
        Product product = productMapper.toEntity(productDto);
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

    public Product replaceProduct(ProductDto productDto) {
        Product existingProduct = productRepository.findByIdAndState(productDto.getId(), State.ACTIVE).orElse(null);
        if (existingProduct == null) {
            return null;
        }
        existingProduct.setName(productDto.getName());
        existingProduct.setDescription(productDto.getDescription());
        existingProduct.setPrice(productDto.getPrice());
        existingProduct.setImageUrl(productDto.getImageUrl());
        if (productDto.getCategory() != null) {
            Category category = findOrCreateCategory(new Category(productDto.getCategory().getId(), productDto.getCategory().getName()));
            category.setDescription(productDto.getCategory().getDescription());
            existingProduct.setCategory(category);
        } else {
            existingProduct.setCategory(null);
        }
        existingProduct.setLastUpdatedAt(new Date());
        return productRepository.save(existingProduct);
    }

    public Product updateProduct(ProductDto productDto) {
        Product existingProduct = productRepository.findByIdAndState(productDto.getId(), State.ACTIVE).orElse(null);
        if (existingProduct == null) {
            return null;
        }
        if (productDto.getName() != null) {
            existingProduct.setName(productDto.getName());
        }
        if (productDto.getDescription() != null) {
            existingProduct.setDescription(productDto.getDescription());
        }
        if (productDto.getPrice() != null) {
            existingProduct.setPrice(productDto.getPrice());
        }
        if (productDto.getImageUrl() != null) {
            existingProduct.setImageUrl(productDto.getImageUrl());
        }
        if (productDto.getCategory() != null) {
            Category category = findOrCreateCategory(new Category(productDto.getCategory().getId(), productDto.getCategory().getName()));
            category.setDescription(productDto.getCategory().getDescription());
            existingProduct.setCategory(category);
        }
        existingProduct.setLastUpdatedAt(new Date());
        log.info("Updating product with id: {}", existingProduct.getId() + ", Name: " + existingProduct.getName() + ", Description: " + existingProduct.getDescription() + ", Price: " + existingProduct.getPrice() + ", Category: " + existingProduct.getCategory().getName());
        return productRepository.save(existingProduct);
    }

    private Category findOrCreateCategory(Category category) {
        if (category == null) return null;
        Optional<Category> existing = categoryRepository.findByName(category.getName());
        if (existing.isPresent()) {
            return existing.get();
        } else {
            Date now = new Date();
            category.setId(null);
            category.setCreatedAt(now);
            category.setLastUpdatedAt(now);
            category.setState(State.ACTIVE);
            return category;
        }
    }


    public Page<Product> getProductsInPriceRange(BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable) {

        Page<Product> products = productRepository.findByPriceBetweenAndState(minPrice, maxPrice, State.ACTIVE, pageable);
        return products;
    }
}
