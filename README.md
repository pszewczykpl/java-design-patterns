# Java Design Patterns

Clean, self-contained implementations of 10 classic Gang of Four (GoF) design patterns in Java 11 LTS, organized by category with a runnable demo and unit test suite.

## Implemented Patterns

### Creational
- **Singleton** (`ConfigRegistry`) — Thread-safe lazy initialization holder idiom
- **Factory Method** (`NotificationFactory`) — Channel-specific notification factories (Email, SMS)
- **Builder** (`HttpRequest.Builder`) — Fluent immutable HTTP request construction

### Structural
- **Adapter** (`PaymentAdapter`) — Bridges a modern `PaymentProcessor` to a legacy cents-based gateway
- **Decorator** (`TextDecorator`) — Composable text formatting pipeline (trim, uppercase, prefix)
- **Composite** (`FileSystemComposite`) — Recursive file/directory tree size calculation

### Behavioral
- **Strategy** (`PricingStrategy`) — Interchangeable discount calculation policies
- **Observer** (`EventObserver`) — Topic-based `EventBus` with subscribe/unsubscribe support
- **Command** (`TextEditorCommand`) — Reversible buffer edits with undo/redo history stacks
- **Chain of Responsibility** (`SupportChain`) — Severity-aware support ticket routing pipeline

## Requirements

- JDK 11 (LTS)

## Compile and Run

Compile with `javac --release 11`:

```bash
mkdir -p out
find src tests -name "*.java" > sources.txt
javac --release 11 -d out @sources.txt
rm sources.txt
```

Run the demo:

```bash
java -cp out com.pszewczykpl.patterns.Main
```

Run the test suite:

```bash
java -cp out com.pszewczykpl.patterns.DesignPatternsTest
```

Example test output:

```
[PASS] Singleton returns same instance and stores config
[PASS] Factory Method dispatches email and SMS notifications
[PASS] Builder creates immutable HttpRequest with defaults
[PASS] Adapter converts USD double to legacy cents transaction
[PASS] Decorator chains trim, uppercase, and prefix
[PASS] Composite computes nested directory sizes recursively
[PASS] Strategy switches pricing logic at runtime
[PASS] Observer delivers events and respects unsubscribe
[PASS] Command executes, undoes, and redoes edits
[PASS] Chain of Responsibility routes tickets to matching handler

Summary: 10 passed, 0 failed
```
