package com.dev.ProductCatalog.service;

import com.dev.ProductCatalog.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;


@Service
@RequiredArgsConstructor
public class CategoryService implements ICategoryService{


    private final CategoryRepository categoryRepository;

    @Override
    public BigDecimal getAvgPriceByCategory(String categoryName) {
        return categoryRepository.findAveragePriceByCategoryName(categoryName) != null ? BigDecimal.valueOf(categoryRepository.findAveragePriceByCategoryName(categoryName)) : BigDecimal.ZERO;
    }
}
