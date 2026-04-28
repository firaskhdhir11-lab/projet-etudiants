package org.example.apispringboot;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
public class ApiController {

    private final AtomicInteger departementId = new AtomicInteger(3);
    private final List<Map<String, Object>> departements = new ArrayList<>(List.of(
        Map.of("id", 1, "nom", "Informatique"),
        Map.of("id", 2, "nom", "Gestion"),
        Map.of("id", 3, "nom", "Mathématiques")
    ));

    @GetMapping("/api/etudiants")
    public List<Map<String, Object>> getEtudiants() {
        return List.of(
            Map.of("id", 1, "nom", "Dupont", "age", 22, "filiere", "Informatique"),
            Map.of("id", 2, "nom", "Martin", "age", 23, "filiere", "Gestion"),
            Map.of("id", 3, "nom", "Nguyen", "age", 21, "filiere", "Mathématiques")
        );
    }

    @GetMapping("/api/departements")
    public List<Map<String, Object>> getDepartements() {
        return departements;
    }

    @PostMapping("/api/departements")
    public Map<String, Object> createDepartement(@RequestBody Map<String, String> request) {
        String nom = request.get("nom");
        Map<String, Object> dept = Map.of(
            "id", departementId.incrementAndGet(),
            "nom", nom != null ? nom : ""
        );
        departements.add(dept);
        return dept;
    }
}
