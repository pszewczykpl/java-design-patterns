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

import java.util.Arrays;
import java.util.Collections;
import java.util.Objects;

public final class DesignPatternsTest {
    private static int passed = 0;
    private static int failed = 0;

    private static void assertEquals(Object expected, Object actual, String label) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError(label + " - expected: " + expected + ", actual: " + actual);
        }
    }

    private static void assertTrue(boolean condition, String label) {
        if (!condition) {
            throw new AssertionError(label + " - expected true");
        }
    }

    private static void run(String name, Runnable test) {
        try {
            test.run();
            passed++;
            System.out.println("[PASS] " + name);
        } catch (Throwable t) {
            failed++;
            System.out.println("[FAIL] " + name + ": " + t.getMessage());
        }
    }

    public static void main(String[] args) {
        run("Singleton returns same instance and stores config", () -> {
            ConfigRegistry a = ConfigRegistry.getInstance();
            ConfigRegistry b = ConfigRegistry.getInstance();
            assertTrue(a == b, "same reference");
            a.clear();
            a.set("app.name", "patterns");
            assertEquals("patterns", b.get("app.name", "none"), "shared state");
        });

        run("Factory Method dispatches email and SMS notifications", () -> {
            NotificationFactory email = new NotificationFactory.EmailFactory();
            NotificationFactory sms = new NotificationFactory.SmsFactory();
            assertEquals("[EMAIL] To: a@b.com | Body: Hi", email.dispatch("a@b.com", "Hi"), "email");
            assertEquals("[SMS] To: +48123 | Text: OTP", sms.dispatch("+48123", "OTP"), "sms");
        });

        run("Builder creates immutable HttpRequest with defaults", () -> {
            HttpRequest req = new HttpRequest.Builder("post", "https://example.com")
                    .header("Accept", "application/json")
                    .body("payload")
                    .timeoutMs(1500)
                    .build();
            assertEquals("POST", req.getMethod(), "uppercase method");
            assertEquals("application/json", req.getHeaders().get("Accept"), "header");
            assertEquals(1500, req.getTimeoutMs(), "timeout");
        });

        run("Adapter converts USD double to legacy cents transaction", () -> {
            PaymentAdapter.PaymentProcessor adapter =
                    new PaymentAdapter.LegacyBankAdapter(new PaymentAdapter.LegacyBankGateway());
            assertEquals("LEGACY_OK:CUST-42:1999", adapter.charge("42", 19.99), "adapter charge");
        });

        run("Decorator chains trim, uppercase, and prefix", () -> {
            TextDecorator.TextFormatter formatter = new TextDecorator.PrefixDecorator(
                    new TextDecorator.UppercaseDecorator(
                            new TextDecorator.TrimDecorator(new TextDecorator.PlainTextFormatter())),
                    ">> ");
            assertEquals(">> HELLO", formatter.format("  hello  "), "decorated text");
        });

        run("Composite computes nested directory sizes recursively", () -> {
            FileSystemComposite.DirectoryComposite root = new FileSystemComposite.DirectoryComposite("root")
                    .add(new FileSystemComposite.FileLeaf("a.txt", 100))
                    .add(new FileSystemComposite.DirectoryComposite("sub")
                            .add(new FileSystemComposite.FileLeaf("b.txt", 250))
                            .add(new FileSystemComposite.FileLeaf("c.txt", 50)));
            assertEquals(400L, root.getSizeBytes(), "recursive size");
        });

        run("Strategy switches pricing logic at runtime", () -> {
            PricingStrategy.OrderPricer pricer =
                    new PricingStrategy.OrderPricer(new PricingStrategy.NoDiscountStrategy());
            assertEquals(100.0, pricer.calculateTotal(100.0), "no discount");

            pricer.setStrategy(new PricingStrategy.PercentageDiscountStrategy(20));
            assertEquals(80.0, pricer.calculateTotal(100.0), "20% discount");

            pricer.setStrategy(new PricingStrategy.ThresholdDiscountStrategy(150.0, 25.0));
            assertEquals(175.0, pricer.calculateTotal(200.0), "threshold discount applied");
            assertEquals(120.0, pricer.calculateTotal(120.0), "below threshold");
        });

        run("Observer delivers events and respects unsubscribe", () -> {
            EventObserver.EventBus bus = new EventObserver.EventBus();
            EventObserver.AuditLogListener listener = new EventObserver.AuditLogListener();
            bus.subscribe("user.login", listener);
            bus.publish("user.login", "u1");
            bus.publish("user.login", "u2");
            bus.unsubscribe("user.login", listener);
            bus.publish("user.login", "u3");
            assertEquals(Arrays.asList("user.login:u1", "user.login:u2"), listener.getEntries(), "events");
        });

        run("Command executes, undoes, and redoes edits", () -> {
            TextEditorCommand.TextBuffer buffer = new TextEditorCommand.TextBuffer();
            TextEditorCommand.CommandHistory history = new TextEditorCommand.CommandHistory();
            history.run(new TextEditorCommand.AppendCommand(buffer, "Hello"));
            history.run(new TextEditorCommand.AppendCommand(buffer, " World"));
            assertEquals("Hello World", buffer.getText(), "after two appends");
            assertTrue(history.undo(), "undo succeeds");
            assertEquals("Hello", buffer.getText(), "after undo");
            assertTrue(history.redo(), "redo succeeds");
            assertEquals("Hello World", buffer.getText(), "after redo");
        });

        run("Chain of Responsibility routes tickets to matching handler", () -> {
            SupportChain.SupportHandler chain = new SupportChain.BillingHandler();
            chain.linkWith(new SupportChain.TechnicalHandler())
                    .linkWith(new SupportChain.EscalationHandler());

            String r1 = chain.handle(new SupportChain.SupportTicket("billing", 1, "Invoice copy"));
            String r2 = chain.handle(new SupportChain.SupportTicket("technical", 3, "API timeout"));
            String r3 = chain.handle(new SupportChain.SupportTicket("technical", 5, "DB outage"));

            assertEquals("BillingTeam resolved: Invoice copy", r1, "billing");
            assertEquals("TechSupport resolved: API timeout", r2, "technical");
            assertEquals("EscalationDesk took ownership: DB outage", r3, "escalation");
            assertEquals(Collections.emptyList().size(), 0, "sanity");
        });

        System.out.println("\nSummary: " + passed + " passed, " + failed + " failed");
        if (failed > 0) {
            System.exit(1);
        }
    }
}
