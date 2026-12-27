package com.dev.ProductCatalog.service;

import com.dev.ProductCatalog.dto.DummyProductDto;
import com.dev.ProductCatalog.model.Category;
import com.dev.ProductCatalog.model.Product;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;



@Service
public class DummyProductService implements  IProductService{

    // Ways to integrate 3rd party API
    // REST Template
    // REST Client
    // Feign Client - study

    private RestClient restClient;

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

    private Product from(DummyProductDto dummyProductDto){
        Product product = new Product();
        product.setName(dummyProductDto.getTitle());
        product.setDescription(dummyProductDto.getDescription());
        product.setPrice(dummyProductDto.getPrice());
        product.setId(dummyProductDto.getId());

        product.setCategory(new Category(dummyProductDto.getCategory()));
        return product;
    }
}
