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

    public static final class PlainTextFormatter implements TextFormatter {
        @Override
        public String format(String input) {
            return input == null ? "" : input;
        }
    }

    public abstract static class FormatterDecorator implements TextFormatter {
        protected final TextFormatter wrapped;

        protected FormatterDecorator(TextFormatter wrapped) {
            this.wrapped = wrapped;
        }
    }

    public static final class TrimDecorator extends FormatterDecorator {
        public TrimDecorator(TextFormatter wrapped) {
            super(wrapped);
        }

        @Override
        public String format(String input) {
            return wrapped.format(input).trim();
        }
    }

    public static final class UppercaseDecorator extends FormatterDecorator {
        public UppercaseDecorator(TextFormatter wrapped) {
            super(wrapped);
        }

        @Override
        public String format(String input) {
            return wrapped.format(input).toUpperCase();
        }
    }

    public static final class PrefixDecorator extends FormatterDecorator {
        private final String prefix;

        public PrefixDecorator(TextFormatter wrapped, String prefix) {
            super(wrapped);
            this.prefix = prefix;
        }

        @Override
        public String format(String input) {
            return prefix + wrapped.format(input);
        }
    }
}
