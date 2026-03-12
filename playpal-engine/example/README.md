# API curl examples

This project currently exposes one HTTP endpoint:

- `POST /api/transfers`

The examples in this folder assume:

- the app is running locally on `http://localhost:8080`
- the PostgreSQL database from `src/main/resources/application.yaml` is available
- the referenced account IDs already exist in the `accounts` table
- both accounts use the same currency

## Start the application

```bash
./mvnw spring-boot:run
```

## Optional: seed two demo accounts in PostgreSQL

There is no account-creation API yet, so you can insert demo data directly into the database before trying the curl examples:

```text
INSERT INTO accounts (owner_name, balance, currency, version)
VALUES
  ('Alice', 5000, 'EUR', 0),
  ('Bob', 0, 'EUR', 0);
```

Then note the generated IDs and export them before running the examples:

```bash
export BASE_URL=http://localhost:8080
export FROM_ACCOUNT_ID=1
export TO_ACCOUNT_ID=2
export MISSING_ACCOUNT_ID=999999
```

## Available examples

Each request now has its own file:

- `01-successful-transfer.sh` → successful transfer (`201 Created`)
- `02-invalid-amount.sh` → invalid amount (`400 Bad Request`)
- `03-same-account-transfer.sh` → same-account transfer (`400 Bad Request`)
- `04-missing-target-account.sh` → missing target account (`404 Not Found`)
- `05-insufficient-funds.sh` → insufficient funds (`400 Bad Request`)

Run a specific example with:

```bash
./example/01-successful-transfer.sh
./example/02-invalid-amount.sh
./example/03-same-account-transfer.sh
./example/04-missing-target-account.sh
./example/05-insufficient-funds.sh
```

Or inspect the generated request files:

```bash
ls -1 example
cat example/01-successful-transfer.sh
```

## Success response shape

A successful request returns JSON like this:

```json
{
  "transferId": 1,
  "fromAccountId": 1,
  "toAccountId": 2,
  "amount": 1000,
  "currency": "EUR",
  "status": "COMPLETED"
}
```

## Error response shape

Validation and business errors are returned as RFC 9457 problem details. For example:

```json
{
  "type": "about:blank",
  "title": "Bad Request",
  "status": 400,
  "detail": "Transfer amount must be greater than zero.",
  "instance": "/api/transfers"
}
```



