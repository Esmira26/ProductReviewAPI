package com.example.productreviewapi.repository;

import com.example.productreviewapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findByName(String name);
    List<Product> findByStockLessThan(int stock);

    @Query("SELECT p FROM Product p " +
            "WHERE (:active IS NULL OR p.isActive = :active) " +
            "AND (:maxStock IS NULL OR p.stock < :maxStock)")
    List<Product> searchProducts(@Param("active") Boolean active,
                                 @Param("maxStock") Integer maxStock);
}
