package com.projet.etudiants.config;

import com.projet.etudiants.model.Etudiant;
import com.projet.etudiants.repository.EtudiantRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(EtudiantRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                List<Etudiant> etudiants = List.of(
                    new Etudiant(null, "TN001234", "Ahmed Ben Ali",     LocalDate.of(2001, 3, 15)),
                    new Etudiant(null, "TN005678", "Sana Trabelsi",     LocalDate.of(2002, 7, 22)),
                    new Etudiant(null, "TN009101", "Mohamed Jebali",    LocalDate.of(2000, 11, 5)),
                    new Etudiant(null, "TN001122", "Ines Mansouri",     LocalDate.of(2003, 1, 30)),
                    new Etudiant(null, "TN003344", "Yassine Gharbi",    LocalDate.of(2001, 9, 18)),
                    new Etudiant(null, "TN005566", "Rania Bouzid",      LocalDate.of(2002, 4, 12)),
                    new Etudiant(null, "TN007788", "Khalil Hamrouni",   LocalDate.of(2000, 6, 25))
                );
                repository.saveAll(etudiants);
                System.out.println("✅ " + etudiants.size() + " étudiants initialisés en base de données.");
            }
        };
    }
}
