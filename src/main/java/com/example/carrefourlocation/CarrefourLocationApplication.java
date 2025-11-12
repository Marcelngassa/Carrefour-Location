package com.example.carrefourlocation;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.carrefourlocation.model.Vehicle;
import com.example.carrefourlocation.repository.VehicleRepository;

@SpringBootApplication
public class CarrefourLocationApplication {

    public static void main(String[] args) {
        SpringApplication.run(CarrefourLocationApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(VehicleRepository repo) {
        return args -> {
            repo.save(new Vehicle(null, "Renault Clio", "Compacte, 5 portes", 40.0, true));
            repo.save(new Vehicle(null, "Peugeot 208", "Citadine", 38.0, true));
            repo.save(new Vehicle(null, "Toyota Corolla", "Berline", 55.0, true));
        };
    }
}
