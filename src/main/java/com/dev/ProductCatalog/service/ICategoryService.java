package com.dev.ProductCatalog.service;

import java.math.BigDecimal;

public interface ICategoryService {
    public BigDecimal getAvgPriceByCategory(String categoryName);
}

