package org.example.springv2lab11;

import lombok.extern.slf4j.Slf4j;
import org.example.springv2lab11.controller.BookController;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@Slf4j
@SpringBootApplication
public class Springv2lab11Application {

    public static void main(String[] args) {
        SpringApplication.run(Springv2lab11Application.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(BookController bookController) {
        return args -> {
            bookController.start();
        };
    }
}

