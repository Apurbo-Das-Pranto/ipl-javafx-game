#!/usr/bin/env bash
set -e
# Run from project root: scripts/run-server.sh
cd "$(dirname "$0")/.."
./mvnw -DskipTests package
echo "Starting server..."
java -cp target/classes Server.Server
