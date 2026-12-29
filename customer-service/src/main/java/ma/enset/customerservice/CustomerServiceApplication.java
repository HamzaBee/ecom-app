package ma.enset.customerservice;

import ma.enset.customerservice.config.CustomerConfigParams;
import ma.enset.customerservice.entities.Customer;
import ma.enset.customerservice.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
@EnableConfigurationProperties(CustomerConfigParams.class)
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(CustomerRepository customerRepository) {
        return args -> {
            List<String> names = List.of("Hamza", "Mehdi", "Khadija", "Aymane","Younes");
            names.forEach(name -> {
                customerRepository.save(Customer.builder()
                        .name(name)
                        .email(name + "@gmail.com")
                        .build());
            });

        };

    }
}
