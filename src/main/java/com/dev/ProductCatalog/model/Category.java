package com.dev.ProductCatalog.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Category extends BaseEntity {

    @Column(unique = true)
    private String name;
    private String description;

    public Category(String name) {
        this.setName(name); 
    }

    // this depends on query frequency - in e-commerence getting products for a given category is common
    // that's why we keep bidirectional relation ship between product and category with (many to one)
    // If we skip mapped by then it will create a new join table for category to product list
    @OneToMany(mappedBy = "category")
    private List<Product> productList;

    public Category(Long id, String name) {
        this.setId(id);
        this.setName(name);
    }
}
