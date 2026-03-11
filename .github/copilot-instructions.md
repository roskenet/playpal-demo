# PlayPal Demo — Copilot Instructions

## Project Overview

PlayPal is a money-transfer demo application. Users own accounts; accounts hold a balance; transfers move money between accounts.

Two modules:
- `playpal-engine/` — Spring Boot 4.0.3 / Java 25 backend (Maven)
- `playpal-frontend/` — Next.js 16 / React 19 / TypeScript frontend (npm)

---

## Backend

### Stack
| Concern | Choice |
|---|---|
| Language | Java 25 |
| Framework | Spring Boot 4.0.3 |
| Build | Maven (`./mvnw`) |
| Persistence | Spring Data JPA + Flyway + PostgreSQL |
| BDD tests | Cucumber 7.15.0 + JUnit Platform |

### Persistence defaults

- Use **Spring Data JPA with Flyway and PostgreSQL from the beginning** for backend persistence.
- Use **H2 for automated tests**, configured so Flyway migrations run there as well.
- Prefer proper entities, repositories, and schema migrations over temporary in-memory persistence when implementing backend features.
- Keep the production and test persistence model aligned; avoid test-only domain shortcuts that diverge from the real schema.

### Key packages
```
de.zalando.demo.playpal          # @SpringBootApplication entry point
de.zalando.demo.playpal.api      # REST controllers
de.zalando.demo.playpal.domain   # Entities / value objects
de.zalando.demo.playpal.repository  # Spring Data repositories
de.zalando.demo.playpal.service  # Business logic
de.zalando.demo.playpal.cucumber # Cucumber test infrastructure (step defs go here)
```

### Build commands
```bash
cd playpal-engine
./mvnw clean package          # build + test
./mvnw test                   # tests only
./mvnw spring-boot:run        # run locally
```

### Domain model

```
User      : username, email (unique)
Account   : userId (FK), balance (long — stored as cents), currency
Transfer  : fromAccountId, toAccountId, amount, currency,
            timestamp, reference (optional), status (immutable)
```

Business rules:
- Amounts are integers representing the smallest currency unit (500 = EUR 5.00).
- Transfers are rejected when the source account has insufficient balance.
- No account balance may go negative.
- Transfers are immutable once created (full audit trail).

### REST API (to implement)
```
POST   /api/accounts                    create account
GET    /api/accounts/{id}               get balance
GET    /api/users/{id}/account          get user's account
POST   /api/transfers                   initiate transfer
GET    /api/accounts/{id}/transfers     list transfer history
GET    /api/transfers/{id}              get transfer details
```

---

## Testing

### Cucumber setup
- Runner: `de.zalando.demo.playpal.cucumber.CucumberTest`
- Spring config: `de.zalando.demo.playpal.cucumber.CucumberSpringConfiguration`
- Feature files: `playpal-engine/src/test/resources/features/`
- Glue package: `de.zalando.demo.playpal.cucumber`

### HTTP client in step definitions

**Use `org.springframework.boot.resttestclient.TestRestTemplate`** — this is the correct class for Spring Boot 4.x. Do **not** use `org.springframework.boot.test.web.client.TestRestTemplate` (that is the old Spring Boot 2/3 location).

The Spring context starts on a random port. `TestRestTemplate` is auto-configured and can be injected directly:

```java
@Autowired
private TestRestTemplate restTemplate;
```

Use it to make requests against the running server:

```java
ResponseEntity<AccountDto> response =
    restTemplate.getForEntity("/api/accounts/{id}", AccountDto.class, accountId);
```

### Step definition style

- Model Java step definitions after the checked-in Kotlin example in `.github/stepdefexamples.kt`.
- Use Cucumber `DataTable`/`asMaps()`-style table-driven setup and assertions for readable scenarios.
- In step definitions, prefer seeding and verification through repositories where appropriate, while still exercising the application through HTTP requests with `TestRestTemplate`.
- Keep step definitions small, intention-revealing, and focused on scenario language; move business logic into services and helper methods instead of embedding it in step code.

---

## Frontend

### Stack
| Concern | Choice |
|---|---|
| Framework | Next.js 16 (App Router) |
| Language | TypeScript 5 |
| UI library | Ant Design 6 |
| Styling | Tailwind CSS 4 |

### Build commands
```bash
cd playpal-frontend
npm install
npm run dev     # dev server → http://localhost:3000
npm run build   # production build
npm run lint    # ESLint
```

Path alias `@/*` maps to `src/*`.

---

## Workflow conventions

- Follow a **test-first / BDD** approach: write Gherkin scenarios before implementing production code.
- Add scenarios to `.feature` files, implement step definitions in the `cucumber` package, then make them pass.
- Store monetary amounts as **long integers** (cents), never floating-point.
- Seed data for manual/integration testing: Alice, Bob, Charlie, Dave each have a pre-seeded account.
- Apply **Clean Code** principles: use descriptive names, small focused classes/methods, explicit responsibilities, and avoid duplicating logic across controllers, services, repositories, and step definitions.
- Prefer clean architecture boundaries: controllers handle transport, services own business rules, repositories handle persistence, and tests express behavior rather than implementation details.
- Document developer-facing changes in `CHANGELOG.md` and update it whenever implementation changes are made.
- Keep `CHANGELOG.md` brief and high-signal: use step-based entries that give developers a rough overview of what changed.
