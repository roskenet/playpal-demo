#!/usr/bin/env zsh

set -euo pipefail

: "${BASE_URL:=http://localhost:8080}"
: "${FROM_ACCOUNT_ID:=1}"
: "${TO_ACCOUNT_ID:=2}"
: "${MISSING_ACCOUNT_ID:=999999}"

echo "# Successful transfer -> expected 201 Created"
curl -i \
  -X POST "$BASE_URL/api/transfers" \
  -H 'Content-Type: application/json' \
  -d "{\"fromAccountId\":$FROM_ACCOUNT_ID,\"toAccountId\":$TO_ACCOUNT_ID,\"amount\":1000,\"reference\":\"Invoice 2026-03\"}"

echo

echo "# Invalid amount -> expected 400 Bad Request"
curl -i \
  -X POST "$BASE_URL/api/transfers" \
  -H 'Content-Type: application/json' \
  -d "{\"fromAccountId\":$FROM_ACCOUNT_ID,\"toAccountId\":$TO_ACCOUNT_ID,\"amount\":0,\"reference\":\"Invalid zero amount\"}"

echo

echo "# Same account transfer -> expected 400 Bad Request"
curl -i \
  -X POST "$BASE_URL/api/transfers" \
  -H 'Content-Type: application/json' \
  -d "{\"fromAccountId\":$FROM_ACCOUNT_ID,\"toAccountId\":$FROM_ACCOUNT_ID,\"amount\":1000,\"reference\":\"Self transfer\"}"

echo

echo "# Missing target account -> expected 404 Not Found"
curl -i \
  -X POST "$BASE_URL/api/transfers" \
  -H 'Content-Type: application/json' \
  -d "{\"fromAccountId\":$FROM_ACCOUNT_ID,\"toAccountId\":$MISSING_ACCOUNT_ID,\"amount\":1000,\"reference\":\"Missing target account\"}"

echo

echo "# Insufficient funds -> expected 400 Bad Request"
curl -i \
  -X POST "$BASE_URL/api/transfers" \
  -H 'Content-Type: application/json' \
  -d "{\"fromAccountId\":$FROM_ACCOUNT_ID,\"toAccountId\":$TO_ACCOUNT_ID,\"amount\":999999999,\"reference\":\"Too much money\"}"

