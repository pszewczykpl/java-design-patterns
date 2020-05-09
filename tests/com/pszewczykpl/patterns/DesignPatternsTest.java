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
}
