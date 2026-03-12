# CHANGELOG

Developer-facing overview of project changes.

## step-001: Initial setup

- Repository initialized with `playpal-engine/` and `playpal-frontend/`.
- Baseline Spring Boot and Next.js project structure added.
- Initial Copilot project guidance established.

## step-002: Payment transfer backend

- Added a Flyway-managed payment schema with persisted accounts and immutable transfers.
- Implemented the backend payment transfer flow and `POST /api/transfers`.
- Added Java Cucumber step definitions to execute `payment.feature` against the running app.
- Added coverage and API handling for unsuccessful payments so insufficient-funds requests return a stable error message without mutating balances.
