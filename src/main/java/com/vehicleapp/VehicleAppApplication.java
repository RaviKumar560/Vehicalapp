package com.vehicleapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class VehicleAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(VehicleAppApplication.class, args);
    }

}
