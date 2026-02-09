package com.arpitaandjava;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients(basePackages = "com.arpitaandjava.rest")
@SpringBootApplication

public class EnrollnmentServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(EnrollnmentServiceApplication.class, args);
    }

}
