# Package Router Queue

## Project overview

Package Router Queue is a focused Java Maven implementation of a warehouse router. It accepts package records, processes them by priority, assigns each accepted package to a belt, and reports accurate throughput.

## Problem statement

A simple FIFO queue can starve priority packages, while retries and repeated input can cause duplicate processing. This project makes ordering, identity, assignment, and metrics explicit.

## Features

- Priority queue with deterministic tie-breaking
- Lifetime de-duplication by package ID
- Safe retry/re-enqueue handling
- Round-robin belt assignment
- Throughput based on successful assignments
- Line-oriented input validation and readable event output
- JUnit unit, edge-case, and end-to-end tests

## Technology used

- Java 17
- Maven
- JUnit 5
- Java standard library collections and APIs

## Project structure

```text
src/main/java/com/example/packagerouter/
  Main.java
  belt/BeltAssigner.java
  input/PackageInputProcessor.java
  metrics/ThroughputMetrics.java
  model/PackageAssignment.java
  model/PackageItem.java
  queue/PackageQueue.java
  service/PackageRouter.java
src/test/java/com/example/packagerouter/PackageRouterTest.java
pom.xml
README.md
prompt.md
```

## Setup instructions

Install JDK 17 or newer and Maven 3.8 or newer. From the project root, run the commands below.

## Compile

```bash
mvn compile
```

## Run

```bash
mvn exec:java -Dexec.mainClass=com.example.packagerouter.Main
```

The project does not require the exec plugin for compilation. Alternatively, package it and run the compiled main class with the Java 17 runtime.

## Run tests

```bash
mvn test
```

## Example input

The built-in example uses one `id,priority` record per line:

```text
PKG-100,10
PKG-200,90
PKG-100,10
PKG-300,90
bad-input
PKG-400,0
```

## Example output

```text
ENQUEUE id=PKG-100 priority=10
ENQUEUE id=PKG-200 priority=90
DUPLICATE id=PKG-100
ENQUEUE id=PKG-300 priority=90
INVALID input=bad-input reason=expected id,priority
ENQUEUE id=PKG-400 priority=0
DEQUEUE id=PKG-200 priority=90
ASSIGNED BELT BELT-1 id=PKG-200
DEQUEUE id=PKG-300 priority=90
ASSIGNED BELT BELT-2 id=PKG-300
DEQUEUE id=PKG-100 priority=10
ASSIGNED BELT BELT-1 id=PKG-100
DEQUEUE id=PKG-400 priority=0
ASSIGNED BELT BELT-2 id=PKG-400
THROUGHPUT processed=4
```

## Priority-ordering design

Priority values are integers from 0 through 100. Higher values are processed first. Equal priorities use insertion sequence as the tie-breaker, which makes replayed runs deterministic.

## Duplicate-handling design

`PackageQueue` keeps a set of every accepted ID for the router lifetime. A repeated ID is rejected whether it is still queued, already processed, or being retried. Only the first package record for an ID can be dequeued or assigned.

## Belt-assignment design

`BeltAssigner` assigns accepted packages in round-robin order across a configured, non-empty list of belt names. Its state is separate from queue ordering and can be replaced later.

## Throughput metrics design

`ThroughputMetrics` increments only after a belt assignment is created. Rejected duplicates and invalid input therefore cannot inflate the processed count.

## Error handling

Blank IDs and priorities outside 0-100 throw a meaningful `IllegalArgumentException` at model construction. The input processor catches malformed records, null records, and invalid numbers, emits an `INVALID` event, and continues processing later records. A null package submitted directly to the router is also rejected safely.

## Testing strategy

The test suite verifies basic queue behavior, priority ordering, stable ties, duplicate input before and after processing, retry attempts, empty input, invalid data, metric accuracy, belt rotation, queue size, and a complete deterministic event sequence.

## Architecture and design choices

The model is immutable. `PackageQueue` owns ordering and identity acceptance, `PackageRouter` coordinates the workflow and output, `BeltAssigner` owns belt policy, `ThroughputMetrics` owns the counter, and `PackageInputProcessor` owns parsing. Dependencies are supplied to the router, avoiding global state and keeping each class testable.

## Trade-offs

Lifetime de-duplication is deliberately strict and means a failed external belt operation would need a new policy if retries should be allowed. The current challenge has no external failures, so rejecting all re-enqueues gives the strongest no-duplicate guarantee. The in-memory queue is simple and fast, but it does not persist state across process restarts.

## Future improvements

- Add a configurable retry policy with idempotency keys and explicit failure states
- Read from standard input or a message broker
- Persist accepted IDs and metrics
- Add structured logging and monitoring
- Support priority aging if starvation prevention is required