package kh.edu.istad.restfulapi.repository;

import kh.edu.istad.restfulapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    // SQL or Native Query
    @Query(
            nativeQuery = true,
            value = "SELECT * FROM products WHERE is_available = ?1 AND quantity > ?2"
    )
    List<Product> findAvailableProductUsingSQL(Boolean isAvailable, Integer quantity);

    // JPQL
    @Query("""
            SELECT obj
            FROM Product obj
            WHERE obj.isAvailable = :isAvailable AND obj.quantity > :quantity
            """)
    List<Product> findAvailableProductUsingJPQL(Boolean isAvailable, Integer quantity);

}