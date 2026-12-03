# Account Management Service (scaffold)

Scaffold for story **SCAFFOLD-SVC-001** (AC-1): Node.js + Express backend with
PostgreSQL connection helper, environment-based configuration and a health check.
Stack: Node.js, Express, PostgreSQL (`pg`), bcrypt, argon2, jsonwebtoken
(the latter three are declared dependencies only; not wired into any endpoint yet).

## Configuration

All configuration comes from environment variables (see `.env.example`):

| Variable                                                 | Required | Description                                     |
| -------------------------------------------------------- | -------- | ----------------------------------------------- |
| `PORT`                                                   | yes      | HTTP port                                       |
| `PGHOST`, `PGPORT`, `PGDATABASE`, `PGUSER`, `PGPASSWORD` | yes      | PostgreSQL connection                           |
| `PGSSL`                                                  | no       | `true` to enable TLS (default `false`)          |
| `PGSSL_REJECT_UNAUTHORIZED`                              | no       | Verify server cert when TLS on (default `true`) |

Startup exits with a non-zero code if a required variable is missing or the
database is unreachable (`SELECT 1` is run eagerly at startup).

## Run

```bash
npm install
export PORT=3000 PGHOST=... PGPORT=5432 PGDATABASE=... PGUSER=... PGPASSWORD=...
npm start
curl http://localhost:3000/health   # {"status":"ok"}
```

## Checks

```bash
npm run lint
npm run format:check
npm test   # DB-backed startup test runs only when PG* variables are set
```
