# ForestTech Watch – Angular frontend

## Requirements
- Node.js 20.19+ or 22.12+ (recommended for Angular 21)
- npm

## Run
1. Start the Spring Boot backend at `http://localhost:8080/foresttech-watch`.
2. Install dependencies:

   ```bash
   npm install
   ```

3. Start Angular:

   ```bash
   npm start
   ```

4. Open `http://localhost:4200`.

The dashboard loads seeded sample articles from the backend. The Articles Explorer supports keyword, category and source filters with pagination. The RSS Sources page displays configured feeds. Use the "Collect RSS feeds" button to trigger a real feed fetch.

## Backend API
The frontend expects:
- `GET /foresttech-watch/api/articles`
- `GET /foresttech-watch/api/articles/{id}`
- `GET /foresttech-watch/api/articles/meta/categories`
- `GET /foresttech-watch/api/sources`
- `GET /foresttech-watch/api/dashboard/stats`
- `POST /foresttech-watch/api/ingestion/run`

Swagger UI is available at `http://localhost:8080/foresttech-watch/doc`.

If you change the backend URL, update `base` in `src/app/api.service.ts`.
