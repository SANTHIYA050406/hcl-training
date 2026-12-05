# Price Aggregator

## Problem Statement
Fetch prices from three simulated slow suppliers using sequential execution, ExecutorService with Callable, and CompletableFuture.allOf().

## Concepts Used
- Java Multithreading
- ExecutorService
- Callable and Future
- CompletableFuture
- exceptionally() for exception handling

## Execution Results

| Method | Execution Time |
|---|---:|
| Sequential | 4542 ms |
| ExecutorService + Callable | 2011 ms |
| CompletableFuture.allOf() | 2020 ms |

## Error Handling
Supplier 3 intentionally fails. The failure is handled using try-catch in the first two approaches and exceptionally() in CompletableFuture.

## Learning Outcome
Learned concurrent execution, asynchronous programming, exception handling, and performance comparison in Java.