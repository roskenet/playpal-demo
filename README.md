# PlayPal

PlayPal is a demonstration project that models the core functionality of a **PayPal-style online payment platform**. It serves as a reference implementation for practising test-driven development (TDD) with agentic AI tooling.

Registered users can transfer funds in real time between their accounts via a straightforward web application. The platform is intentionally scoped to highlight the essential business workflows of a peer-to-peer payment service: account management, balance enquiries, and money transfers.

## Domain Model

The following core domain entities reflect the PayPal business model:

| Entity | Description |
|---|---|
| **User** | A registered account holder on the platform, identified by a unique username and e-mail address. |
| **Account** | A wallet belonging to a user, holding a balance in a given currency. Each user has exactly one account. |
| **Transfer** | A real-time movement of funds from one account to another. Transfers are immutable once completed and carry a timestamp, amount, currency, and optional reference note. |

## Business Rules

The following invariants must be enforced by the engine at all times:

- A transfer is only processed if the sender's account holds sufficient funds.
- Accounts cannot carry a negative balance (no overdraft facility).
- Transfers are recorded regardless of outcome (success or failure) to provide a complete audit trail.
- All monetary amounts are stored and transmitted as integers with no decimal places; clients are responsible for formatting them for display, for example, an internal value of 500 represents EUR 5,00.

## The playpal-webapp

The web application allows a registered user to:

- View their current account balance.
- Browse their full transfer history (sent and received).
- Submit a transfer to another user's account by specifying the recipient's username, the amount, and an optional reference.

## The playpal-engine

The backend exposes a REST API that implements all operations on accounts and transfers. It acts as the authoritative source of truth for all financial data.

Key API responsibilities:
- Account creation and balance retrieval.
- Initiating and validating transfers between accounts.
- Retrieving transfer history for a given account.

## Technical Details

**Frontend (`playpal-webapp`)**
- Next.js
- TypeScript
- Ant Design

**Backend (`playpal-engine`)**
- Java 25
- Maven
- Spring Boot 4.0.3, Spring Data JPA, Spring Web MVC
- PostgreSQL (production) and H2 (testing) with Flyway schema migration

## Development Process

All features to be implemented are specified as **Gherkin feature files** and follow a **TDD-centric workflow**:

1. A feature is described in plain English using Gherkin (`Given / When / Then` syntax).
2. Acceptance tests are derived directly from the feature file.
3. Implementation proceeds until all acceptance tests pass.

This process is designed to be driven by agentic AI tooling. The Gherkin feature files serve as the primary input for an AI agent, which uses them to generate tests and implement the corresponding business logic. The domain model and business rules documented above provide the AI with the necessary context to produce correct and consistent implementations.

To call the API from a cucumber step definition, then use the class `org.springframework.boot.resttestclient.TestRestTemplate`.

## Limitations

This is a demonstration project. It does not implement authentication or authorisation. All API endpoints are publicly accessible, and user identity is assumed rather than verified. In lieu of a login flow, the web application provides a simple dropdown menu allowing the user to impersonate one of four pre-seeded accounts: Alice, Bob, Charlie, or Dave.
