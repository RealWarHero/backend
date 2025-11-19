# Event Ticket Platform — Backend

A minimal Java 21 Spring Boot backend for the Event Ticket Platform. Designed for local development with Docker Compose (Postgres, Keycloak in dev mode, Adminer). This README is focused, copy‑ready, and contains everything a developer needs to run and use the API locally.

---

## Requirements
- Java 21  
- Maven  
- Docker & Docker Compose

---

## Quick start

```bash
git clone https://github.com/RealWarHero/backend.git
cd backend

# start Postgres, Keycloak and Adminer
docker-compose up --build -d

# build and run backend
mvn clean package
mvn spring-boot:run
```

Default application port: **8080**.

---

## Docker Compose (what it runs)
- **db** — PostgreSQL (host port 5432). Default DB: **postgres**, user: **postgres**.  
- **adminer** — Adminer UI (host port 8888).  
- **keycloak** — Keycloak in dev mode (host port 9090). Dev admin user: **admin / admin**.

---

## Authentication
- Uses Keycloak (OIDC). Endpoints expect Bearer JWTs.  
- Controllers read `@AuthenticationPrincipal Jwt` and extract the user id via `parseUserId(jwt)`.  
- Organizer-restricted endpoints require the organizer role.

---

## API (concise)

Base path: `/api/v1`

### Events
- `POST /api/v1/events` — Create event (organizer) — body: `CreateEventRequestDto` — 201  
- `PUT /api/v1/events/{eventId}` — Update event (organizer) — body: `UpdateEventRequestDto` — 200  
- `GET /api/v1/events` — List events for organizer (paginated) — 200  
- `GET /api/v1/events/{eventId}` — Get event details (organizer) — 200 / 404  
- `DELETE /api/v1/events/{eventId}` — Delete event (organizer) — 204

### Published events (public)
- `GET /api/v1/published-events` — List published events (q optional, paginated) — 200  
- `GET /api/v1/published-events/{eventId}` — Published event details — 200 / 404

### Tickets
- `GET /api/v1/tickets` — List tickets for authenticated user (paginated) — 200  
- `GET /api/v1/tickets/{ticketId}` — Ticket details — 200 / 404  
- `GET /api/v1/tickets/{ticketId}/qr-codes` — Download ticket QR code (PNG) — 200 (image/png)

### Ticket types / purchase
- `POST /api/v1/events/{eventId}/ticket-types/{ticketTypeId}/tickets` — Purchase ticket — 204

### Ticket validation
- `POST /api/v1/ticket-validations` — Validate ticket (body: `TicketValidationRequestDto`) — 200

---

## Example requests

Replace `<token>`, `<eventId>`, `<ticketId>`, `<ticketTypeId>`.

List published events (public):
```bash
curl "http://localhost:8080/api/v1/published-events?page=0&size=10"
```

List organizer events:
```bash
curl -H "Authorization: Bearer <token>" "http://localhost:8080/api/v1/events?page=0&size=10"
```

Create event:
```bash
curl -X POST -H "Content-Type: application/json" -H "Authorization: Bearer <token>" \
  -d '{"title":"My Event","description":"desc","startsAt":"2025-12-01T18:00:00Z"}' \
  http://localhost:8080/api/v1/events
```

Purchase ticket:
```bash
curl -X POST -H "Authorization: Bearer <token>" \
  "http://localhost:8080/api/v1/events/<eventId>/ticket-types/<ticketTypeId>/tickets"
```

Validate ticket:
```bash
curl -X POST -H "Content-Type: application/json" \
  -d '{"id":"<ticketId>","method":"QR"}' \
  http://localhost:8080/api/v1/ticket-validations
```

Download QR code:
```bash
curl -H "Authorization: Bearer <token>" \
  http://localhost:8080/api/v1/tickets/<ticketId>/qr-codes --output ticket.png
```

---

## Build & tests
- Build: `mvn clean package`  
- Run: `mvn spring-boot:run`  
- Tests: `mvn test`

---

## Notes
- Keycloak runs in dev mode with admin/admin — do not use these credentials in production. Create/import the realm `event-ticket-platform` and client `event-ticket-platform-app` to match your issuer and client configuration.  
- `spring.jpa.hibernate.ddl-auto=update` is suitable for development only; use migrations for production.  
- If you want interactive API docs later, I can add springdoc OpenAPI and a small SecurityConfig snippet to expose Swagger UI.
