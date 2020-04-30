package com.pszewczykpl.patterns.behavioral;

/**
 * Chain of Responsibility pattern routing support tickets across specialized handlers.
 */
public final class SupportChain {

    private SupportChain() {
    }

    public static final class SupportTicket {
        private final String category;
        private final int severity;
        private final String summary;

        public SupportTicket(String category, int severity, String summary) {
            this.category = category;
            this.severity = severity;
            this.summary = summary;
        }

        public String getCategory() {
            return category;
        }

        public int getSeverity() {
            return severity;
        }

        public String getSummary() {
            return summary;
        }
    }
}
