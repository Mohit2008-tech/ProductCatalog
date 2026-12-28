package com.dev.ProductCatalog.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class DummyProductDto {

    // field names should be same as external API attributes - else jakson will not be able to map the response to this DTO
    private Long id;
    private String title;
    private String description;
    private BigDecimal price;
    private String category;
    private String thumbnail;
    private String brand;

}
