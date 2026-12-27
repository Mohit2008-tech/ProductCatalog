package com.dev.ProductCatalog.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Category extends BaseEntity {
    private String name;
    private String description;

    public Category(String name) {
        this.setName(name);
    }

    // this depends on query frequency - in e-commerence getting products for a given category is common
    // that's why we keep bidirectional relation ship between product and category with (many to one)
    private List<Product> productList;
}
