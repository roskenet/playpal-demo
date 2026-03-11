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
| BDD tests | Cucumber 7.15.0 + JUnit Platform |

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
