#!/usr/bin/env zsh

set -euo pipefail

: "${BASE_URL:=http://localhost:8080}"
: "${FROM_ACCOUNT_ID:=1}"
: "${MISSING_ACCOUNT_ID:=999999}"

curl -i \
  -X POST "$BASE_URL/api/transfers" \
  -H 'Content-Type: application/json' \
  -d "{\"fromAccountId\":$FROM_ACCOUNT_ID,\"toAccountId\":$MISSING_ACCOUNT_ID,\"amount\":1000,\"reference\":\"Missing target account\"}"

