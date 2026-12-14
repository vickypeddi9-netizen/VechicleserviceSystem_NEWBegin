# Vehicle Registration System

A starter application with a React frontend and a Spring Boot backend.

## Requirements

- Node.js 20.19+ and npm
- Java 21
- Java 21

## Run the backend

From `backend/`:

```sh
docker compose -f ../docker-compose.yml up -d db
./gradlew bootRun
```

The backend runs at <http://localhost:8080>. Its health endpoint is
<http://localhost:8080/api/health>.

## Run with PostgreSQL using Docker

From the repository root:

```sh
docker compose up --build
```

This starts the backend on port 8080 and PostgreSQL on port 5432. The database
data is stored in the `postgres_data` Docker volume. Set `POSTGRES_PASSWORD`
before starting the stack to override the local-development default.

The backend exposes CRUD endpoints at `/api/customers` and `/api/vehicles`.
Both resources support `GET` collection/item, `POST`, `PUT /{id}`, and
`DELETE /{id}`. Registration `POST`s are idempotent: customer phone numbers
and vehicle registration numbers identify existing records, so retries return
the existing resource rather than creating another. Phone numbers are trimmed
and vehicle registration numbers are trimmed and uppercased before matching.

## Run the frontend

From `frontend/`:

```sh
npm install
npm run dev
```

Open the URL printed by Vite (normally <http://localhost:5173>). The Vite
development server proxies `/api` requests to the backend on port 8080.

## Build

```sh
cd frontend && npm run build
cd ../backend && ./gradlew build
```
