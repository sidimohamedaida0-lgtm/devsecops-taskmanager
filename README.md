# TaskManager - Projet DevSecOps

API REST de gestion de taches (Spring Boot 4, Java 21, base H2) livree par un pipeline DevSecOps.

## API

| Methode | Route | Description |
|---|---|---|
| GET | `/api/tasks` | Liste des taches (`?status=TODO`, `IN_PROGRESS`, `DONE`) |
| GET | `/api/tasks/{id}` | Detail d'une tache |
| POST | `/api/tasks` | Creer une tache |
| PUT | `/api/tasks/{id}` | Modifier une tache |
| DELETE | `/api/tasks/{id}` | Supprimer une tache |

## Pipeline

Gitleaks -> Build + tests (JaCoCo) -> SonarCloud (Quality Gate) -> Image Docker -> Test -> OWASP ZAP (DAST) -> Trivy -> Push Docker Hub

## Supervision

```
cd monitoring
copy .env.example .env   (puis choisir un mot de passe)
docker compose up -d
```
Prometheus : http://localhost:9090 - Grafana : http://localhost:3001
