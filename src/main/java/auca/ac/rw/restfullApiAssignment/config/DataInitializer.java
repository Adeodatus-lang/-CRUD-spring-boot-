package auca.ac.rw.restfullApiAssignment.config;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import auca.ac.rw.restfullApiAssignment.modal.ecommerce.Product;
import auca.ac.rw.restfullApiAssignment.repository.ProductRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ProductRepository productRepository;

    public DataInitializer(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if(productRepository.count() == 0) {
            Product p1 = new Product();
            p1.setName("Laptop");
            p1.setDescription("High performance laptop");
            p1.setPrice(1200.00);
            p1.setCategory("Electronics");
            p1.setStockQuantity(50);
            p1.setBrand("Dell");

            Product p2 = new Product();
            p2.setName("Smartphone");
            p2.setDescription("Latest model smartphone");
            p2.setPrice(800.00);
            p2.setCategory("Electronics");
            p2.setStockQuantity(100);
            p2.setBrand("Samsung");

            Product p3 = new Product();
            p3.setName("Headphones");
            p3.setDescription("Noise cancelling headphones");
            p3.setPrice(150.00);
            p3.setCategory("Accessories");
            p3.setStockQuantity(200);
            p3.setBrand("Sony");

            productRepository.saveAll(List.of(p1, p2, p3));
        }
    }
}
