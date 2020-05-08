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
