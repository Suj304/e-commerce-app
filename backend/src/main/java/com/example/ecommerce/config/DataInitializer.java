package com.example.ecommerce.config;

import com.example.ecommerce.model.UserAccount;
import com.example.ecommerce.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner init(UserRepository users, PasswordEncoder encoder) {
        return args -> {
            if (users.findByUsername("admin").isEmpty()) {
                UserAccount ua = new UserAccount("admin", encoder.encode("adminpass"), "ROLE_ADMIN");
                users.save(ua);
                System.out.println("Created dev admin user: admin / adminpass");
            }
        };
    }
}
