# ForestTech Watch – Local demo kit

This kit contains two independent projects:
- `foresttech-watch-backend`: Spring Boot REST API + PostgreSQL + RSS collection.
- `foresttech-watch-frontend`: Angular dashboard.

## Run order

### 1. Start the database and backend
Requirements: Java 21, Maven 3.9+, Docker.

```bash
cd foresttech-watch-backend
docker compose up -d
mvn spring-boot:run
```

Wait until Spring Boot starts. It creates six sample articles and two RSS sources automatically.

Check: http://localhost:8080/api/dashboard/stats

### 2. Start Angular
Requirements: Node.js 20.19+ or 22.12+, npm.

Open a second terminal:

```bash
cd foresttech-watch-frontend
npm install
npm start
```

Open: http://localhost:4200

### 3. Demonstrate live RSS collection
Click **Collect RSS feeds** in the Angular app, or run:

```bash
curl -X POST http://localhost:8080/api/ingestion/run
```

RSS feed availability depends on the publisher and internet access. The demo data is preloaded, so the app remains demonstrable even if a feed is temporarily unavailable.

## Useful API calls
- `GET http://localhost:8080/api/articles`
- `GET http://localhost:8080/api/articles?keyword=forest`
- `GET http://localhost:8080/api/articles?category=Forest%20Fires`
- `GET http://localhost:8080/api/sources`
- `GET http://localhost:8080/api/dashboard/stats`

## Troubleshooting
- Port 5432 in use: change the host side of the port mapping in `docker-compose.yml`.
- Port 8080 in use: set `server.port` in `application.properties`.
- Port 4200 in use: run `npm start -- --port 4201`.
- Backend cannot connect to PostgreSQL: check `docker compose ps` and credentials in `application.properties`.
- Angular cannot reach API: make sure backend is running and `app.frontend-origin` matches Angular's URL.

This is an educational prototype. It is not production-ready and should not be exposed publicly without authentication, stricter feed URL validation / SSRF protection, migrations, rate limiting, monitoring and security review.
