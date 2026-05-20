# Travel Maps

A multimodal trip planner. Compose a single itinerary that spans flights, ground transport, and stays — the layer that sits naturally between a flight search and a turn-by-turn navigation app, where neither alone tells the whole story.

Pick an origin and a destination, and Travel Maps produces an ordered set of segments: the surface leg to your departure airport, the flight itself, and the onward transit to your final stop. Edit any segment, add stops or stays in between, and watch the running cost update live.

**Planned home:** `app.alexanderaverin.dev/Travel-Maps`

## Stack

| Layer | Technology |
|---|---|
| Frontend | React 19, TypeScript, Vite, MapLibre GL |
| Backend | Java 25, Spring Boot, Maven |
| Persistence | Spring Data JPA, Hibernate Spatial, PostgreSQL 16 with PostGIS |
| Migrations | Flyway |
| External data | Amadeus Self-Service (flights), OpenStreetMap (tiles) |

## Layout

```
.
├── backend/
│   ├── pom.xml
│   └── src/main/java/dev/alexanderaverin/travelmaps/
│       ├── TravelMapsApplication.java
│       ├── api/            REST controllers
│       ├── config/         Web and security configuration
│       ├── dto/            Request and response payloads
│       ├── model/          JPA entities
│       ├── repository/     Spring Data repositories
│       └── service/        Business logic, including route planning
├── frontend/
│   └── src/
│       ├── api/            Typed HTTP client
│       ├── components/     React components, including the map view
│       └── types/          Shared TypeScript types
├── docker-compose.yml      Local PostGIS for development
└── README.md
```

## Prerequisites

- JDK 25 (Eclipse Temurin recommended)
- Maven 3.9 or newer
- Node 20 or newer with npm
- Docker Desktop (for the local PostgreSQL container)

Verify the toolchain:

```sh
java -version
mvn -version
node -version
docker --version
```

## Running locally

Start the database:

```sh
docker compose up -d
```

Run the backend from the project root:

```sh
cd backend
mvn spring-boot:run
```

The API will be available on `http://localhost:8080`. Flyway applies migrations automatically on startup.

In a separate terminal, run the frontend:

```sh
cd frontend
npm install
npm run dev
```

The UI is then served from `http://localhost:5173`, with API requests proxied to the backend.

## API

| Method | Path | Description |
|---|---|---|
| `GET` | `/api/health` | Liveness probe |
| `POST` | `/api/trips` | Create a trip |
| `GET` | `/api/trips` | List trips |
| `GET` | `/api/trips/{id}` | Retrieve a single trip with its segments |
| `POST` | `/api/trips/plan` | Plan a multimodal route between two points |

Example:

```sh
curl -X POST http://localhost:8080/api/trips/plan \
  -H "Content-Type: application/json" \
  -d '{"originLat":43.6532,"originLng":-79.3832,"destLat":48.8566,"destLng":2.3522}'
```

## Configuration

The backend reads Amadeus credentials from the environment:

```
AMADEUS_CLIENT_ID
AMADEUS_CLIENT_SECRET
```

See `.env.example` for the full list. Register an Amadeus Self-Service developer account to obtain credentials.

## Credits

Flight data via the [Amadeus Self-Service APIs](https://developers.amadeus.com).
Map tiles &copy; OpenStreetMap contributors.
