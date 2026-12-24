# Product Exchange

A Spring Boot product catalog for the cross-application REST integration assignment. It stores and manages this application's products in its own H2 database, exposes CRUD endpoints, and fetches the partner catalog through the partner's REST API. The browser labels local and external products separately. A failed partner request does not interrupt local catalog operations.

## Team and deployments

- Student ID: **73705** (Mykhailo Liebiediev, [Wonkiest29](https://github.com/Wonkiest29))
- Partner student ID: **71536** (Vladyslav Khoroshun, [Vladyslav-Khoroshun-71536](https://github.com/Vladyslav-Khoroshun-71536))
- This application: **[https:](https://silver.coffeedev.dev/)**
- Partner application: ****
- Partner GitHub repository: https://github.com/Vladyslav-Khoroshun-71536/product-exchange

## Run locally

Requires JDK 17 or newer. Set `PARTNER_API_URL` to the partner application's origin (for example `https://partner.example.edu`), then run:

```powershell
$env:PARTNER_API_URL = "https://partner.example.edu"
./gradlew bootRun
```

Open http://localhost:8080. The local database is persisted under `./data/`. The partner setting is optional; when blank or unreachable, local CRUD remains available and the page reports that external data is unavailable.

## REST API

Local products use JSON objects shaped like `{ "id": 1, "name": "Desk lamp", "description": "Adjustable", "price": 79.99 }`.

| Method | Path | Result |
| --- | --- | --- |
| `GET` | `/api/products` | List local products |
| `GET` | `/api/products/{id}` | Read one local product; `404` if absent |
| `POST` | `/api/products` | Create a product; returns `201` and the saved object |
| `PUT` | `/api/products/{id}` | Replace editable fields; `404` if absent |
| `DELETE` | `/api/products/{id}` | Delete; returns `204` |
| `GET` | `/api/external/products` | Fetch partner products through `GET {PARTNER_API_URL}/api/products` |

Example create request:

```http
POST /api/products
Content-Type: application/json

{"name":"Desk lamp","description":"Adjustable","price":79.99}
```

Example local response:

```json
{"id":1,"name":"Desk lamp","description":"Adjustable","price":79.99}
```

External response envelope:

```json
{"available":true,"source":"external","products":[{"id":7,"name":"Mug","description":"Ceramic","price":12.5}]}
```

When the partner is unconfigured or unavailable, the endpoint responds with `available: false` and an empty `products` array. The agreed partner contract must expose `GET /api/products` using the product JSON fields above.

## Architecture

```mermaid
flowchart LR
  Browser[Web interface] -->|local CRUD /api/products| AppA[This Spring Boot application]
  Browser -->|external view| AppA
  AppA -->|JPA| DBA[(This application's H2 database)]
  AppA -->|GET /api/products| AppB[Partner REST application]
  AppB -->|JPA / own data access| DBB[(Partner's own database)]
```

## Screenshots

Add screenshots showing both sections populated after both applications are deployed and connected. Suggested paths: `docs/screenshots/catalog-local-and-partner.png`.
