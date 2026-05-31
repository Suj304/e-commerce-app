#!/usr/bin/env bash
# Simple script to POST sample products to the backend import endpoint
set -e
BASE=${1:-http://localhost:8080}
curl -s -X POST "$BASE/api/products/import" -H "Content-Type: application/json" --data-binary @data/sample-products.json | jq '.'
