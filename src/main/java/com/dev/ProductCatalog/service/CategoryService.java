package com.dev.ProductCatalog.service;

import com.dev.ProductCatalog.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;


@Service
public class CategoryService implements ICategoryService{


    private CategoryRepository categoryRepository;
    CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public BigDecimal getAvgPriceByCategory(String categoryName) {
        return categoryRepository.findAveragePriceByCategoryName(categoryName) != null ? BigDecimal.valueOf(categoryRepository.findAveragePriceByCategoryName(categoryName)) : BigDecimal.ZERO;
    }
}
