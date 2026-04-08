#!/bin/bash
# Kafka Topics Creation Script
# Run this script to create all required Kafka topics for the scheduler platform

KAFKA_BOOTSTRAP_SERVERS="${KAFKA_BOOTSTRAP_SERVERS:-localhost:9092}"
PARTITIONS="${PARTITIONS:-3}"
REPLICATION_FACTOR="${REPLICATION_FACTOR:-1}"

TOPICS=(
    "node-status"
    "binding-events"
    "zone-capacity"
    "workload-scheduling"
)

echo "Creating Kafka topics at $KAFKA_BOOTSTRAP_SERVERS"
echo "Partitions: $PARTITIONS, Replication Factor: $REPLICATION_FACTOR"
echo ""

for topic in "${TOPICS[@]}"; do
    echo "Creating topic: $topic"
    kafka-topics.sh --bootstrap-server "$KAFKA_BOOTSTRAP_SERVERS" \
        --create \
        --topic "$topic" \
        --partitions "$PARTITIONS" \
        --replication-factor "$REPLICATION_FACTOR" \
        --if-not-exists
    echo ""
done

echo "Listing all topics:"
kafka-topics.sh --bootstrap-server "$KAFKA_BOOTSTRAP_SERVERS" --list