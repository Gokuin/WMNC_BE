# When's My Next Cup (Backend)

Spring Boot backend for **When's My Next Cup** (local-first).

## Prereqs
- Java 21 (recommended) or Java 17+
- Maven (`mvn`) installed

## Run
```bash
mvn spring-boot:run
```

Backend will start at: http://localhost:8080

## API (V1)
### Doses
- `GET  /api/doses`
- `POST /api/doses`  body: `{ "mg": 120, "timestamp": "2026-02-02T15:04:05Z", "note": "pour over" }`
  - `timestamp` optional (defaults to now)
- `DELETE /api/doses/{id}`

### Settings
- `GET /api/settings`
- `PUT /api/settings` body: `{ "halfLifeHours": 5, "thresholdMg": 80, "notifyEnabled": true }`

### Status
- `GET /api/status`
Returns estimated current caffeine (mg), and when it will drop below threshold.

## Notes
- Uses exponential decay based on half-life:
  `level(t) = Σ dose_i * 0.5 ^ ((t - time_i) / halfLife)`
- Persists data in an embedded H2 database (file-based) under `./data/`.
- CORS is enabled for `http://localhost:5173` (Vite dev server).
