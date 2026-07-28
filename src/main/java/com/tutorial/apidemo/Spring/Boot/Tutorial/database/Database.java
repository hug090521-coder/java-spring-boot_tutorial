package com.tutorial.apidemo.Spring.Boot.Tutorial.database;

import com.tutorial.apidemo.Spring.Boot.Tutorial.models.Product;
import com.tutorial.apidemo.Spring.Boot.Tutorial.repositoris.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class Database {
    //logger
    private static final Logger logger  = LoggerFactory.getLogger(Database.class);

    @Bean // chạy ngay khi app được chạy, và chỉ chạy 1 lần duy nhất
    CommandLineRunner initDatabase(ProductRepository productRepository) {
        return new CommandLineRunner() {
            @Override
            public void run(String... args) throws Exception {
                Product productA = new Product("Macbook pro 16 inch", 2020, 2400.0, "");
                Product productB = new Product("Iphone Air", 2026, 945.2, "");

                // lưu 2 bản ghi này vào trong database
//                logger.info("insert data: "+productRepository.save(productA));
//                logger.info("insert data: "+productRepository.save(productB));
            }
        };
    }

}
