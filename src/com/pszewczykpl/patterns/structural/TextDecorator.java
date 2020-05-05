package com.pszewczykpl.patterns.structural;

/**
 * Decorator pattern composing reusable text transformations at runtime.
 */
public final class TextDecorator {

    private TextDecorator() {
    }

    public interface TextFormatter {
        String format(String input);
    }
}
