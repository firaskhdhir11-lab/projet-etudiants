package com.projet.etudiants;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EtudiantsApplication {

    public static void main(String[] args) {
        SpringApplication.run(EtudiantsApplication.class, args);
        System.out.println("🚀 API Étudiants démarrée sur http://localhost:8080/api/etudiants");
    }
}
