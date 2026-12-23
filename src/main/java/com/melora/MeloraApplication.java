package com.melora;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MeloraApplication {
    private static final Logger log = LoggerFactory.getLogger(MeloraApplication.class);
    public static void main(String[] args) {
        SpringApplication.run(MeloraApplication.class, args);
        log.info("Melora application started successfully");
    }

}
