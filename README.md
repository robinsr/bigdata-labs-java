Big Data Labs
=============

A multi-project Gradle workspace for hands-on Java practice with concepts and tools common in “big data” engineering.

This repo is designed as a study playground to refresh Java skills and explore concurrency, streaming, batch processing, and memory management.

## Structure

This project uses Gradle’s multi-project build setup. Each subproject is self-contained, with its own build file, entrypoints, and resources.

### Subprojects

- **gc-lab**  

Experiments with Java heap allocation, garbage collectors (G1, ZGC, Shenandoah), and profiling using JFR and GC logs.

- **log-analyzer**  

Multithreaded log file analyzer. Reads local log files concurrently, counts patterns (e.g., errors), and explores concurrency constructs such as thread pools and virtual threads.

- **kafka-io**  

Basic Kafka producer/consumer clients using the official `kafka-clients` library. Demonstrates event publishing, partitioning, consumer groups, offset management, and backpressure. Includes a `docker-compose.yaml` file to spin up a local Apache Kafka broker in KRaft mode.

- **spark-java-batch**  

Placeholder for batch ETL jobs using Apache Spark (Java API). Will demonstrate reading raw datasets, transformations, partitioning, and writing Parquet output.

## Getting Started

### Prerequisites

- JDK 25 (installed via [SDKMAN!](https://sdkman.io/)) for compiling and running project code  
- Gradle 9.x (wrapper included)  
- Docker Desktop (for local Kafka)

### Setup

```bash
# Build all subprojects
./gradlew build

# Run individual modules
./gradlew :gc-lab:run
./gradlew :log-analyzer:run
./gradlew :kafka-io:runProducer
./gradlew :kafka-io:runConsumer
```

### Kafka

To start Kafka locally:

```bash
docker compose up -d
```

This launches a single-node Kafka broker (KRaft mode) on `localhost:9092`.

## Notes

- Each subproject may include its own README with details and checkpoints.
- This repo is a **learning playground**, not production software. The focus is on exploring APIs, tuning knobs, and building intuition for distributed data systems.


✦ Future additions may include:

- Spark Structured Streaming jobs  
- Schema evolution experiments with Avro/Protobuf  
- Dead-letter queues and error handling patterns  
- Integration with monitoring/metrics
