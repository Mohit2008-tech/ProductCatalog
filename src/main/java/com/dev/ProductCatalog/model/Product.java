package com.dev.ProductCatalog.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@Table(indexes = @Index(name = "idx_product_name", columnList = "name"))
public class Product extends BaseEntity {

    private String name;
    @Column(precision = 19, scale = 4)
    private BigDecimal price;
    private String description;
    private String imageUrl;

    // Cascade Type All help to cascade the operations from product to category. For example if we delete a product then it will also delete the category associated with it.
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "category_id")
    private Category category;

}
