# CRD-Backend

Spring Boot (3.x, Java 17+) backend for the [clash-royale-draft](https://github.com/raujimenez/clash-royale-draft) frontend. It proxies the official [Clash Royale API](https://developer.clashroyale.com/) and returns a player's trophies and cards.

## Configuration

| Env var | Property | Default | Purpose |
| --- | --- | --- | --- |
| `CLASH_TOKEN` | `clash-token` | empty | API token from developer.clashroyale.com (required for real requests) |
| `CORS_ALLOWED_ORIGINS` | `cors.allowed-origins` | `http://localhost:3000` | Comma-separated frontend origins allowed by CORS |

The token is bound to the IP addresses you register with the Clash Royale developer portal. Do not put it in `application.properties`.

## Run

```sh
export CLASH_TOKEN=your-token
./mvnw spring-boot:run
```

The server listens on http://localhost:8080.

## API

`GET /getPlayer/{playerTag}` (URL-encode the `#`, e.g. `%23ABC123`) returns `{ "trophies": ..., "cards": [...] }`.

Errors are returned as `{ "error": "..." }`: `404` player not found, `429` upstream rate limit, `502` invalid token or other upstream failure.

## Test

```sh
./mvnw test
```
