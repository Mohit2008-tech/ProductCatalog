package com.dev.ProductCatalog.repository;

import com.dev.ProductCatalog.model.Product;
import com.dev.ProductCatalog.model.enums.State;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findByIdAndState(Long id, State state);
    Page<Product> findByPriceBetweenAndState(BigDecimal minPrice, BigDecimal maxPrice, State state, Pageable pageable);

    // JPQL query to fetch all products with their categories using a left join fetch - resolve N+1 problem
    //@Query("select  p from Product p left join fetch p.category c")
    @Override
    @EntityGraph(attributePaths = {"category"})
    List<Product> findAll();
}
