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

    public abstract static class SupportHandler {
        private SupportHandler next;

        public SupportHandler linkWith(SupportHandler next) {
            this.next = next;
            return next;
        }

        public final String handle(SupportTicket ticket) {
            if (canHandle(ticket)) {
                return process(ticket);
            }
            if (next != null) {
                return next.handle(ticket);
            }
            return "UNHANDLED: " + ticket.getSummary();
        }

        protected abstract boolean canHandle(SupportTicket ticket);
        protected abstract String process(SupportTicket ticket);
    }

    public static final class BillingHandler extends SupportHandler {
        @Override
        protected boolean canHandle(SupportTicket ticket) {
            return "billing".equalsIgnoreCase(ticket.getCategory()) && ticket.getSeverity() <= 2;
        }

        @Override
        protected String process(SupportTicket ticket) {
            return "BillingTeam resolved: " + ticket.getSummary();
        }
    }

    public static final class TechnicalHandler extends SupportHandler {
        @Override
        protected boolean canHandle(SupportTicket ticket) {
            return "technical".equalsIgnoreCase(ticket.getCategory()) && ticket.getSeverity() <= 3;
        }

        @Override
        protected String process(SupportTicket ticket) {
            return "TechSupport resolved: " + ticket.getSummary();
        }
    }

    public static final class EscalationHandler extends SupportHandler {
        @Override
        protected boolean canHandle(SupportTicket ticket) {
            return true;
        }

        @Override
        protected String process(SupportTicket ticket) {
            return "EscalationDesk took ownership: " + ticket.getSummary();
        }
    }
}
