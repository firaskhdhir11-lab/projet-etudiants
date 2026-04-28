# projet-etudiant

Ce dépôt est organisé pour une architecture micro services complète avec découverte de services, communication inter-services, gateway API, front-end Next.js et application mobile.

## Structure attendue

- `api-spring-boot/` : micro service étudiant
- `grading-service/` : micro service gestion des notes
- `eureka-server/` : serveur de découverte Eureka
- `api-gateway/` : API Gateway Spring Cloud Gateway
- `frontend/` : front-end Next.js
- `mobile-app/` : application mobile (Flutter / React Native)
- `docker-compose.yml` : orchestration de l'ensemble

## Workflow GitHub

- Toutes les modifications doivent être isolées dans la branche `version-3` reconstruite à partir de `version-2`.
- Les branches principales (`main`, `version-3`) doivent être protégées.
- Les pushs directs vers ces branches ne doivent pas être autorisés.
- Une review approuvée est requise avant tout merge.

## Règles de review

- Toute PR doit être relue et approuvée dans les 48 heures.
- Les commentaires bloquants doivent être résolus avant le merge.
- La PR doit référencer un ticket Jira du Sprint 3.
- La checklist doit inclure : tests passants, documentation mise à jour, message clair.
- Les modifications de l'architecture doivent être explicitées dans la description.

## Branches recommandées

- `version-2` : base actuelle
- `version-3` : nouvelles évolutions micro services
- `feature/...` ou `bugfix/...` : pour chaque ticket Jira
