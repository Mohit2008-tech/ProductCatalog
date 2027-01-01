package com.dev.ProductCatalog.service;

import com.dev.ProductCatalog.dto.DummyProductDto;
import com.dev.ProductCatalog.dto.DummyProductDtoList;
import com.dev.ProductCatalog.model.Category;
import com.dev.ProductCatalog.model.Product;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class DummyProductService implements  IProductService{

    // Ways to integrate 3rd party API
    // REST Template
    // REST Client
    // Feign Client - study

    private final RestClient restClient;

    public DummyProductService(RestClient.Builder builder){
        this.restClient = builder.build();
    }

    @Override
    public Product getProductById(Long id) {

        try{
            ResponseEntity<DummyProductDto> response = restClient.get().uri("https://dummyjson.com/products/" + id)
                    .retrieve()
                    .toEntity(DummyProductDto.class);
            if(response.getStatusCode().is2xxSuccessful()){
                  return from(response.getBody());
            }
            return null;
        }
        catch (HttpClientErrorException e){
            return null;
        }
    }

    public List<Product> getAllProducts() {
        try {
            ResponseEntity<DummyProductDtoList> response = restClient.get().uri("https://dummyjson.com/products")
                    .retrieve()
                    .toEntity(DummyProductDtoList.class);
            if (response.getStatusCode().is2xxSuccessful()) {
                DummyProductDtoList products = response.getBody();
                return products.getProducts().stream()

                        .map(this::from)
                        .collect(Collectors.toList());
            }
            return Collections.emptyList();
        } catch (RestClientException e) {
            // Handle exception or log error
            return Collections.emptyList();
        }
    }

    private Product from(DummyProductDto dummyProductDto){
        Product product = new Product();
        product.setName(dummyProductDto.getTitle());
        product.setDescription(dummyProductDto.getDescription());
        product.setPrice(dummyProductDto.getPrice());
        product.setId(dummyProductDto.getId());

        product.setImageUrl(dummyProductDto.getThumbnail());
        Category category = new Category(dummyProductDto.getCategory());
        category.setDescription(dummyProductDto.getBrand());
        product.setCategory(category);
        return product;
    }
}
