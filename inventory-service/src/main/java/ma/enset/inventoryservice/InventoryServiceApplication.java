package ma.enset.inventoryservice;

import lombok.extern.slf4j.Slf4j;
import ma.enset.inventoryservice.entities.Product;
import ma.enset.inventoryservice.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
@Slf4j
public class InventoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(ProductRepository productRepository) {
        return args -> {
            List<Product> products = List.of(
                    Product.builder().name("Computer").price(3200).quantity(11).build(),
                    Product.builder().name("Printer").price(1299).quantity(10).build(),
                    Product.builder().name("Smart Phone").price(5400).quantity(8).build()
            );

            productRepository.saveAll(products);
            productRepository.findAll().forEach(p -> log.info("Saved: {}", p));
        };
    }

}
