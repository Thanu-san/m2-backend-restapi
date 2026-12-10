package kh.edu.istad.m2restapi.repository;

import kh.edu.istad.m2restapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    @Query("""
        SELECT p
        FROM Product AS p
        WHERE p.isActive = :isAvailable AND p.qty > :quantity
    """)
    List<Product> findAvailableProduct(
             Boolean isAvailable,
             Integer quantity
    );

}
