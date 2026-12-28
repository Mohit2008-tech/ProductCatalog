package com.dev.ProductCatalog.repository;

import com.dev.ProductCatalog.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

    Optional<Category> findByName(String name);

    // JPQL query to calculate the average price of products in a given category
    @Query("select Avg(p.price) from Product p where p.category.name = :categoryName")
    Double findAveragePriceByCategoryName(String categoryName);
}
