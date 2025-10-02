BigDataLabs - Kafka-IO
======================

## What?

The kafka-io subproject is a standalone Java module for experimenting with Kafka producers and consumers. Its purpose is to provide a hands-on sandbox to understand streaming concepts such as:

- partitioning
- ordering guarantees
- consumer groups
- offset management
- and backpressure. 

Right now it includes a basic producer and consumer that can send and read string messages from a local Kafka broker (running in single-node KRaft mode via Docker). The next steps are to extend these entrypoints with experiments around keys and partitioning, delivery semantics (idempotence and transactions), consumer lag handling, and error recovery strategies.

## Usage

```bash
# Start Kafka if not already running
/usr/local/bin/docker compose -f /Users/ryan/workspace/lang/java/bigdata-labs/docker-compose.yaml -p bigdata-labs up -d

# Or just (Can also run from Intellij Services window)
docker compose up -d

# Optional, watch logs
docker logs -f kafka

# Start the consumer
./gradlew :kafka-io:runConsumer

# In separate term
./gradlew :kafka-io:runProducer
```

## Next Steps

(TODOs when I have more time)

### 1) Control ordering & partitioning

- Add keys to your producer and verify per-partition ordering guarantees.
- Custom partitioning: try keyed vs round-robin, then a simple custom partitioner.
- Check distribution: create a topic with 6 partitions and confirm key → partition mapping is stable.

### 2) Delivery semantics (at-least-once → idempotent → transactions)

- At-least-once: producer retries on, consumer manual commit after processing.
- Idempotent producer: enable idempotence; verify no duplicates under retries.
- Transactions (exactly-once): wrap “read from topic A → process → write to topic B” in a single producer transaction; consumer uses read-process-commit pattern.

### 3) Backpressure & rate control

- Producer side: vary linger.ms, batch.size, compression.type, and send rate. Watch throughput vs latency.
- Consumer side: simulate slow processing, observe lag growth; measure recovery behavior when you speed back up.

### 4) Rebalances & resilience

- Rebalance listener: implement a listener that logs partition assignments/revocations.
- Scale-out test: run two consumers in the same group; watch partitions reassign; kill one, see recovery.
- Graceful shutdown: add signal handling so you flush/commit before exit.

### 5) Error handling & DLQ strategy

- Poison messages: inject malformed payloads; decide when to retry vs dead-letter.
- DLQ topic: route failures with headers (error code, stack, original offset).
- Replay: write a tiny tool to replay DLQ back into main after a fix.

### 6) Serialization beyond strings

- Switch serializers: JSON → Avro or Protobuf.
- Schema evolution: add a field, remove a field; demonstrate backward compatibility.
- If you don’t want a full Schema Registry yet, just enforce schemas in code and keep versions in resources.

### 7) Exactly-once pipeline (mini ETL)

- Build a small A→(process)→B pipeline:
- Producer writes to topic A.
- Consumer reads A, transforms, writes to topic B (same ProducerMain config) using transactions.
- Add a second consumer on B to verify no dupes even under failures.

### 8) Observability you can talk about

- Metrics: instrument send rate, error rate, p50/p95 latency, consumer lag.
- Logs: structured logs with key/partition/offset.
- Profiling: run with JFR + GC logs during high load; note CPU hot spots and GC pauses.

### 9) Ops knobs to understand (and justify)

- Producer: acks, retries, max.in.flight.requests.per.connection, linger.ms, batch.size, compression.type.
- Consumer: max.poll.records, max.partition.fetch.bytes, fetch.min.bytes, session.timeout.ms, enable.auto.commit.
- Topic: partitions, retention, cleanup policy (delete vs compact), min ISR.

### 10) Little experiments (talk-track gold in interviews)

- Hot key skew: make 90% of events share a key and watch one partition become the bottleneck; mitigate via key salting.
- Retention & compaction: switch a topic to compact, send updates by key, and prove latest-value semantics.
- Out-of-order handling: inject out-of-order timestamps; implement a small buffer with watermarking before aggregation.