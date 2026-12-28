package com.dev.ProductCatalog.service;

import com.dev.ProductCatalog.dto.CategoryDto;
import com.dev.ProductCatalog.dto.DummyProductDto;
import com.dev.ProductCatalog.dto.ProductDto;
import com.dev.ProductCatalog.model.Product;
import org.springframework.stereotype.Service;

@Service
public class ProductImportService {

    private DummyProductService suppplierService;
    private StorageProductService storageService;

    ProductImportService (DummyProductService suppplierService, StorageProductService storageService) {
        this.suppplierService = suppplierService;
        this.storageService = storageService;
    }

    public int importProducts() {
        // Implement the logic to import products here
        // For demonstration purposes, let's assume we imported 10 products
        int count = 0;
        for(Product supplierProduct: suppplierService.getAllProducts()){
            ProductDto dto = toImportDto(supplierProduct);
            // Save the dto to your database or perform any other necessary operations
            storageService.createProduct(dto);
            count++;
        }
        return count;
    }
    private ProductDto toImportDto(Product supplierProduct) {
        ProductDto productDto = new ProductDto();
        // We don't have to rely on external supplier's product ID, we can generate our own unique ID for the imported product
        // productDto.setId(supplierProduct.getId());
        productDto.setName(supplierProduct.getName());
        productDto.setDescription(supplierProduct.getDescription());
        productDto.setPrice(supplierProduct.getPrice());
        productDto.setImageUrl(supplierProduct.getImageUrl());
        //similarly, we can create a new CategoryDto for the imported product's category instead of relying on the supplier's category ID
        productDto.setCategory(new CategoryDto(supplierProduct.getCategory().getName(), supplierProduct.getCategory().getDescription()));
        return productDto;
    }
}
