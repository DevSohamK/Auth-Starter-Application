package com.sdws.auth.auth_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

    @SpringBootApplication(scanBasePackages = "com.sdws.auth")
    public class AuthBackendApplication {

        public static void main(String[] args) {
            SpringApplication.run(AuthBackendApplication.class, args);
        }

    }
