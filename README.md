# ForestTech Watch

ForestTech Watch is an educational full-stack project for collecting forestry-related RSS/Atom content, storing and classifying articles, and visualizing them in a dashboard.

It includes:
- **Backend**: Spring Boot + PostgreSQL (`foresttech-watch-backend`)
- **Frontend**: Angular standalone app (`foresttech-watch-frontend`)

---

## What the project does

- Collects articles from configured RSS sources
- Cleans HTML content from feed entries
- Classifies articles into forestry-related categories
- Stores articles in PostgreSQL
- Exposes REST APIs for dashboard stats, article browsing, and source management
- Provides an Angular UI for dashboard, article exploration, and manual feed collection

The backend also seeds demo data at startup (sample articles + initial feed sources) when the database is empty, so the app is usable immediately.

---

## Project structure

```text
Forest-Tech-watch/
├── README.md
├── README-FIRST.md
├── .gitignore
├── foresttech-watch-backend/
│   ├── docker-compose.yml
│   ├── pom.xml
│   └── src/main/
│       ├── java/tn/foresttech/
│       │   ├── ForestTechApplication.java
│       │   ├── config/
│       │   │   ├── CorsConfig.java
│       │   │   └── DataInitializer.java
│       │   ├── controller/
│       │   │   ├── ApiExceptionHandler.java
│       │   │   ├── ArticleController.java
│       │   │   ├── DashboardController.java
│       │   │   ├── FeedSourceController.java
│       │   │   └── IngestionController.java
│       │   ├── model/
│       │   ├── repository/
│       │   ├── scheduler/FeedScheduler.java
│       │   └── service/
│       └── resources/application.properties
└── foresttech-watch-frontend/
    ├── package.json
    ├── angular.json
    └── src/
        ├── main.ts
        └── app/
            ├── app.component.ts
            ├── app.component.html
            ├── api.service.ts
            └── models.ts
```

---

## Prerequisites

### Backend
- Java 21
- Maven 3.9+
- Docker (for PostgreSQL)

### Frontend
- Node.js 20.19+ or 22.12+
- npm

---

## How to run

## 1) Start PostgreSQL and backend

```bash
cd foresttech-watch-backend
docker compose up -d
mvn spring-boot:run
```

Backend base URL:
- `http://localhost:8080/foresttech-watch`

Swagger UI:
- `http://localhost:8080/foresttech-watch/doc`

Health check example:
- `http://localhost:8080/foresttech-watch/api/dashboard/stats`

## 2) Start frontend

Open a second terminal:

```bash
cd foresttech-watch-frontend
npm install
npm start
```

Frontend URL:
- `http://localhost:4200`

The frontend is preconfigured to call:
- `http://localhost:8080/foresttech-watch/api`

---

## API overview

All endpoints are under:
- `/foresttech-watch/api`

### Articles
- `GET /articles` (filters: `keyword`, `category`, `source`, `from`, `to`, `page`, `size`)
- `GET /articles/{id}`
- `GET /articles/meta/categories`
- `GET /articles/meta/sources`

### Sources
- `GET /sources`
- `POST /sources`
- `PUT /sources/{id}`
- `DELETE /sources/{id}`

### Dashboard
- `GET /dashboard/stats`

### Ingestion
- `POST /ingestion/run` (manual RSS collection trigger)

Example:

```bash
curl -X POST http://localhost:8080/foresttech-watch/api/ingestion/run
```

---

## Configuration

The backend supports these environment variables (with defaults in `application.properties`):

- `DB_URL` (default: `jdbc:postgresql://localhost:5432/foresttech`)
- `DB_USER` (default: `foresttech`)
- `DB_PASSWORD` (default: `foresttech`)
- `FRONTEND_ORIGIN` (default: `http://localhost:4200`)
- `COLLECTION_ENABLED` (default: `false`)
- `COLLECTION_INTERVAL_MS` (default: `3600000`)

Notes:
- Scheduled collection exists but is disabled by default (`COLLECTION_ENABLED=false`).
- CORS allows the configured `FRONTEND_ORIGIN` for `/api/**`.

---

## Common troubleshooting

- **Port 5432 already in use**: change host port mapping in `foresttech-watch-backend/docker-compose.yml`.
- **Port 8080 already in use**: change `server.port` in `application.properties`.
- **Port 4200 already in use**: run `npm start -- --port 4201`.
- **Backend cannot connect to DB**: verify `docker compose ps` and DB credentials.
- **Frontend cannot reach backend**: ensure backend is running and `FRONTEND_ORIGIN` matches frontend URL.

---

## Important note

This project is an educational prototype and is not production-ready. Before public exposure, add stronger security hardening (authentication/authorization, stricter feed URL validation and SSRF protections, rate limiting, monitoring, and security review).

