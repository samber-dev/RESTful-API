package kh.edu.istad.ecommerce.repository;

import kh.edu.istad.ecommerce.model.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Test
    void testFindAvailableProductsUsingSQL() {
        List<Product> products = productRepository.findAvailableProductUsingSQL(true,1);
        products.forEach(product -> {
            IO.println("Found product: " + product.getCode() + " - " + product.getName());
        });
    }

    @Test
    void testFindAvailableProductsUsingJPQL() {
        List<Product> products = productRepository.findAvailableProductUsingJPQL(true,1);
        products.forEach(product -> {
            IO.println("Found product: " + product.getCode() + " - " + product.getName());
        });
    }

}