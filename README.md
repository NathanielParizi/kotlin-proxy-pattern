# Proxy in Kotlin

**Pattern type:** Structural (GoF).

An access proxy checks a reader's permission before forwarding a document request to the backing store.

## Design tradeoff

The same interface supports guarded and direct reads. Callers must receive the guarded reference for the check to apply.

## Big O complexity

The proxy adds O(1) time and space beyond the permission check and store call.

## Run the example and tests

With the Kotlin/JVM command-line compiler and a JDK installed, run

```sh
kotlinc ProxyExample.kt PatternTest.kt -d example.jar
kotlin -classpath example.jar ProxyExampleKt
kotlin -classpath example.jar PatternTest
```

Example output

```text
Document A
```
