#!/usr/bin/env bash
set -e
# Run from project root: scripts/run-quick-client.sh
cd "$(dirname "$0")/.."
javac -cp target/classes testclient/QuickTestClient.java
echo "Running QuickTestClient..."
java -cp testclient:target/classes QuickTestClient
