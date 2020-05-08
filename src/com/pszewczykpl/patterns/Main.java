package com.pszewczykpl.patterns;

import com.pszewczykpl.patterns.behavioral.EventObserver;
import com.pszewczykpl.patterns.behavioral.PricingStrategy;
import com.pszewczykpl.patterns.behavioral.SupportChain;
import com.pszewczykpl.patterns.behavioral.TextEditorCommand;
import com.pszewczykpl.patterns.creational.ConfigRegistry;
import com.pszewczykpl.patterns.creational.HttpRequest;
import com.pszewczykpl.patterns.creational.NotificationFactory;
import com.pszewczykpl.patterns.structural.FileSystemComposite;
import com.pszewczykpl.patterns.structural.PaymentAdapter;
import com.pszewczykpl.patterns.structural.TextDecorator;

public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        System.out.println("=== GoF Design Patterns Demo (Java 11) ===");

        // 1. Singleton
        ConfigRegistry config = ConfigRegistry.getInstance();
        config.set("env", "production");
        System.out.println("[Singleton] env=" + ConfigRegistry.getInstance().get("env", "dev"));

        // 2. Factory Method
        NotificationFactory factory = new NotificationFactory.EmailFactory();
        System.out.println("[FactoryMethod] " + factory.dispatch("alice@example.com", "Welcome!"));

        // 3. Builder
        HttpRequest req = new HttpRequest.Builder("POST", "https://api.example.com/v1/orders")
                .header("Content-Type", "application/json")
                .body("{\"id\":42}")
                .timeoutMs(3000)
                .build();
        System.out.println("[Builder] " + req);

        // 4. Adapter
        PaymentAdapter.PaymentProcessor processor =
                new PaymentAdapter.LegacyBankAdapter(new PaymentAdapter.LegacyBankGateway());
        System.out.println("[Adapter] " + processor.charge("1001", 49.95));

        // 5. Decorator
        TextDecorator.TextFormatter formatter = new TextDecorator.PrefixDecorator(
                new TextDecorator.UppercaseDecorator(
                        new TextDecorator.TrimDecorator(new TextDecorator.PlainTextFormatter())),
                "LOG: ");
        System.out.println("[Decorator] " + formatter.format("  hello patterns  "));

        // 6. Composite
        FileSystemComposite.DirectoryComposite root = new FileSystemComposite.DirectoryComposite("root")
                .add(new FileSystemComposite.FileLeaf("README.md", 1200))
                .add(new FileSystemComposite.DirectoryComposite("src")
                        .add(new FileSystemComposite.FileLeaf("Main.java", 3400)));
        System.out.println("[Composite] root size=" + root.getSizeBytes() + " bytes");

        // 7. Strategy
        PricingStrategy.OrderPricer pricer =
                new PricingStrategy.OrderPricer(new PricingStrategy.PercentageDiscountStrategy(15));
        System.out.println("[Strategy] discounted total=" + pricer.calculateTotal(200.0));

        // 8. Observer
        EventObserver.EventBus bus = new EventObserver.EventBus();
        EventObserver.AuditLogListener audit = new EventObserver.AuditLogListener();
        bus.subscribe("order.created", audit);
        bus.publish("order.created", "ORD-501");
        System.out.println("[Observer] audit=" + audit.getEntries());

        // 9. Command
        TextEditorCommand.TextBuffer buffer = new TextEditorCommand.TextBuffer();
        TextEditorCommand.CommandHistory history = new TextEditorCommand.CommandHistory();
        history.run(new TextEditorCommand.AppendCommand(buffer, "Hello "));
        history.run(new TextEditorCommand.AppendCommand(buffer, "Java"));
        history.undo();
        history.run(new TextEditorCommand.AppendCommand(buffer, "Patterns"));
        System.out.println("[Command] buffer=" + buffer.getText());

        // 10. Chain of Responsibility
        SupportChain.SupportHandler chain = new SupportChain.BillingHandler();
        chain.linkWith(new SupportChain.TechnicalHandler())
                .linkWith(new SupportChain.EscalationHandler());
        SupportChain.SupportTicket ticket =
                new SupportChain.SupportTicket("technical", 5, "Production outage");
        System.out.println("[ChainOfResponsibility] " + chain.handle(ticket));
    }
}
