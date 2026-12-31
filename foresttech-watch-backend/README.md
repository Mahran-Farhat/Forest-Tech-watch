# ForestTech Watch – Spring Boot backend

Educational demo: collect forestry-related RSS/Atom items, clean HTML, classify, deduplicate, store in PostgreSQL and expose REST APIs.

## Requirements
- Java 21
- Maven 3.9+
- Docker Desktop / Docker Engine (for PostgreSQL)

## Run locally

1. Start PostgreSQL:

   ```bash
   docker compose up -d
   ```

2. Start the backend:

   ```bash
   mvn spring-boot:run
   ```

3. Open:
   - API articles: http://localhost:8080/api/articles
   - Dashboard stats: http://localhost:8080/api/dashboard/stats
   - RSS sources: http://localhost:8080/api/sources

The database is initialized with six demo articles, so the Angular interface has content even when RSS providers are offline.

## Trigger RSS collection

```bash
curl -X POST http://localhost:8080/api/ingestion/run
```

The initial RSS sources are editable through `GET /api/sources`. RSS availability and feed formats can change; the demo records collection errors in the backend console and keeps the sample data.

## Useful API examples

```bash
curl "http://localhost:8080/api/articles?page=0&size=10"
curl "http://localhost:8080/api/articles?category=Forest%20Fires"
curl "http://localhost:8080/api/articles?keyword=satellite"
curl http://localhost:8080/api/dashboard/stats
```

## Configuration

Override environment variables if needed:
- `DB_URL`
- `DB_USER`
- `DB_PASSWORD`
- `FRONTEND_ORIGIN`
- `COLLECTION_ENABLED`
- `COLLECTION_INTERVAL_MS`

Automatic RSS collection is disabled by default; use the manual collection endpoint for classroom demonstrations. Set `COLLECTION_ENABLED=true` to enable scheduled collection.

## Important notes
- This is a teaching prototype, not a production-hardened ingestion service.
- Before accepting arbitrary RSS URLs from untrusted users, implement SSRF protection, host allowlists, DNS/IP checks, response-size limits and stricter URL validation.
- Respect source terms, robots policies and copyright. The application stores short feed descriptions and links users to original publications.
- Demo article URLs under example.org are illustrative, not real publications.
