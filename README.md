# Vehicle Registration System

A starter application with a React frontend and a Spring Boot backend.

## Requirements

- Node.js 20.19+ and npm
- Java 21
- Java 21

## Run the backend

From `backend/`:

```sh
./gradlew bootRun
```

The backend runs at <http://localhost:8080>. Its health endpoint is
<http://localhost:8080/api/health>.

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
