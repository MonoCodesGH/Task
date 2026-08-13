# Task

**Task** is a lightweight utility class for Java that provides simple asynchronous execution and timing functionality.

The class provides utilities for pausing the current thread, executing functions asynchronously on separate threads, scheduling delayed execution, and printing formatted debug messages containing both the calling class and the current class name.

By wrapping Java's `Thread` API, Task provides a simple interface for common scheduling patterns without requiring callers to manually create and manage threads.

# Features

* Thread-based execution
* Non-blocking asynchronous task spawning
* Delayed task execution
* Second-based timing utilities
* Thread interruption handling
* Formatted debug output
* Automatic caller class detection

# Usage

Import and use the `Task` class directly:

```java
Task.wait(1.5);
```

This pauses the current thread for the specified number of seconds.

## Spawning Tasks

Run a function asynchronously on a new thread:

```java
Task.spawn(() -> {
    System.out.println("Running asynchronously!");
});
```

The calling thread continues execution while the provided function runs independently.

## Delaying Tasks

Schedule a function to execute after a specified delay:

```java
Task.delay(2.0, () -> {
    System.out.println("Executed after two seconds!");
});
```

The delay runs on a separate thread, preventing the caller from being blocked.

## Output Messages

Print a formatted message containing the calling class and the `Task` class:

```java
Task.outputMessage("Hello, world!");
```

Output:

```text
[ExampleClass :: Task]: Hello, world!
```

The calling class is determined from the current thread's stack trace.

# API Reference

| Method                   | Parameters                          | Returns | Description                                                               |
| ------------------------ | ----------------------------------- | ------- | ------------------------------------------------------------------------- |
| `wait(seconds)`          | `seconds: double`                   | `void`  | Pauses the current thread for the specified number of seconds.            |
| `spawn(fn)`              | `fn: Runnable`                      | `void`  | Executes a function asynchronously on a new thread.                       |
| `delay(seconds, fn)`     | `seconds: double`<br>`fn: Runnable` | `void`  | Executes a function asynchronously after the specified delay.             |
| `outputMessage(message)` | `message: String`                   | `void`  | Prints a formatted message containing the caller and current class names. |

## `wait`

```java
Task.wait(1.0);
```

Pauses execution of the current thread for the specified number of seconds.

If the thread is interrupted while waiting, the interruption status is restored using `Thread.currentThread().interrupt()`.

## `spawn`

```java
Task.spawn(() -> {
    // Task code
});
```

Creates and starts a new `Thread` for the supplied `Runnable`.

The function begins execution independently of the thread that called `spawn()`.

## `delay`

```java
Task.delay(3.0, () -> {
    // Delayed task
});
```

Creates an asynchronous task that waits for the specified number of seconds before invoking the supplied `Runnable`.

Internally, `delay()` uses `spawn()` and `wait()` to perform the scheduling.

## `outputMessage`

```java
Task.outputMessage("Initialized successfully.");
```

Outputs a formatted message using the following structure:

```text
[CallingClass :: CurrentClass]: Message
```

The calling class is retrieved from the current thread's stack trace, while the current class is obtained through `MethodHandles.lookup().lookupClass()`.

# Threading

`Task.spawn()` and `Task.delay()` create a new Java `Thread` for every scheduled operation.

Because these threads are independent of the caller:

```java
Task.delay(5.0, () -> {
    System.out.println("Finished!");
});

System.out.println("This executes immediately.");
```

The `"This executes immediately."` message is not blocked by the five-second delay.

For applications that create a large number of scheduled tasks, consider using an `ExecutorService` or another managed concurrency mechanism instead of creating a new thread for every task.

# Error Handling

`Task.wait()` catches `InterruptedException` and restores the current thread's interrupted status:

```java
catch (InterruptedException e) {
    Thread.currentThread().interrupt();
}
```

This allows higher-level code to detect that the thread was interrupted without silently consuming the interruption signal.

# Requirements

Task uses standard Java APIs and requires no external dependencies.

The class relies on:

* `java.lang.Thread`
* `java.lang.Runnable`
* `java.lang.invoke.MethodHandles`
