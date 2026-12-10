package kh.edu.istad.m2restapi.repository;

import kh.edu.istad.m2restapi.model.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

@SpringBootTest
public class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Test
    void testFindAvailableProduct() {
        List<Product> productList = productRepository.findAvailableProduct(true,10);

        productList.forEach(product -> {
            IO.println("Product found: " + product.getId() + "-" + product.getName());
        });
    }
}
