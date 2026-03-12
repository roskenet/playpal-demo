#!/usr/bin/env zsh

set -euo pipefail

: "${BASE_URL:=http://localhost:8080}"
: "${FROM_ACCOUNT_ID:=1}"
: "${TO_ACCOUNT_ID:=2}"

curl -i \
  -X POST "$BASE_URL/api/transfers" \
  -H 'Content-Type: application/json' \
  -d "{\"fromAccountId\":$FROM_ACCOUNT_ID,\"toAccountId\":$TO_ACCOUNT_ID,\"amount\":999999999,\"reference\":\"Too much money\"}"

