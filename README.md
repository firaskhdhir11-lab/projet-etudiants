# 🎓 Projet Gestion Étudiants

Mini-projet complet : **API REST Spring Boot** + **PostgreSQL via Docker** + **Application Flutter**

---

## 📁 Structure du projet

```
projet-etudiants/
│
├── api-spring-boot/          ← API REST Spring Boot
│   ├── src/
│   │   └── main/java/com/projet/etudiants/
│   │       ├── EtudiantsApplication.java
│   │       ├── controller/EtudiantController.java
│   │       ├── model/Etudiant.java
│   │       ├── repository/EtudiantRepository.java
│   │       └── config/DataInitializer.java
│   ├── src/main/resources/
│   │   └── application.properties
│   ├── Dockerfile
│   └── pom.xml
│
├── mobile-app/               ← Application Flutter
│   ├── lib/
│   │   ├── main.dart
│   │   ├── models/etudiant.dart
│   │   ├── services/etudiant_service.dart
│   │   ├── screens/etudiant_list_page.dart
│   │   └── widgets/etudiant_card.dart
│   └── pubspec.yaml
│
├── docker-compose.yml        ← Orchestration Docker
└── README.md
```

---

## ✅ Partie 1 : Lancer l'API avec Docker

### Prérequis
- [Docker Desktop](https://www.docker.com/products/docker-desktop/) installé
- Docker Compose inclus (version >= 2.0)

### Démarrage en une commande

```bash
# Depuis la racine du projet
docker compose up --build
```

L'API sera disponible à :
```
http://localhost:8080/api/etudiants
```

### Arrêt

```bash
docker compose down
```

### Supprimer les volumes (reset BDD)

```bash
docker compose down -v
```

---

## ✅ Partie 2 : API REST — Endpoints

| Méthode | URL                  | Description                   |
|---------|----------------------|-------------------------------|
| GET     | `/api/etudiants`     | Retourne la liste des étudiants |

### Exemple de réponse

```json
[
  {
    "id": 1,
    "cin": "TN001234",
    "nom": "Ahmed Ben Ali",
    "dateNaissance": "2001-03-15"
  },
  {
    "id": 2,
    "cin": "TN005678",
    "nom": "Sana Trabelsi",
    "dateNaissance": "2002-07-22"
  }
]
```

---

## ✅ Partie 3 : Application Flutter

### Prérequis
- [Flutter SDK](https://flutter.dev/docs/get-started/install) >= 3.0
- Un émulateur Android/iOS ou appareil physique

### Configuration de l'URL API

Ouvrez `mobile-app/lib/services/etudiant_service.dart` et adaptez `_baseUrl` :

| Contexte                  | URL à utiliser                        |
|---------------------------|---------------------------------------|
| Émulateur Android         | `http://10.0.2.2:8080`                |
| Appareil physique Android | `http://<VOTRE_IP_LOCALE>:8080`       |
| Simulateur iOS            | `http://localhost:8080`               |

> Pour trouver votre IP locale : `ipconfig` (Windows) ou `ifconfig` / `ip a` (Linux/Mac)

### Lancement

```bash
cd mobile-app

# Installer les dépendances
flutter pub get

# Lancer l'application
flutter run
```

---

## 🔧 Stack technique

| Composant     | Technologie             |
|---------------|-------------------------|
| API REST      | Spring Boot 3.3 / Java 21 |
| ORM           | Spring Data JPA / Hibernate |
| Base de données | PostgreSQL 16           |
| Conteneurisation | Docker + Docker Compose |
| Application mobile | Flutter 3.x           |
| HTTP Client   | package `http` (Flutter) |

---

## 👨‍💻 Auteur

Projet réalisé dans le cadre du cours **Spring Boot 4 + Application Mobile Flutter**  
Formateur : **Wahid Hamdi**
