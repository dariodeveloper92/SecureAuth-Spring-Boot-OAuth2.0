package it.secureauth;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SecureAuthApplication {
    private static final Logger logger = LoggerFactory.getLogger(SecureAuthApplication.class);

    public static void main(String[] args) {
        // Questo metodo statico avvia l'intera applicazione Spring Boot.
        SpringApplication.run(SecureAuthApplication.class, args);
        logger.info("\n \n SecureAuth Application started");

    }

}