package com.dev.ProductCatalog.model;

import com.dev.ProductCatalog.model.enums.State;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public abstract class BaseEntity {

    private Long id;
    private Date createdAt;
    private Date lastUpdatedAt;

    // soft delete a entry in production env - avoiding hard delete
    private State state;

}
