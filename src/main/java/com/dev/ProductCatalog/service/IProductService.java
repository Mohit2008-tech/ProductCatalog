package com.dev.ProductCatalog.service;

import com.dev.ProductCatalog.model.Product;

public interface IProductService {

    Product getProductById(Long id);
}
