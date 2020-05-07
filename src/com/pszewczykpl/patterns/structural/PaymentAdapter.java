package com.pszewczykpl.patterns.structural;

/**
 * Adapter pattern bridging a modern PaymentProcessor interface to a legacy gateway.
 */
public final class PaymentAdapter {

    private PaymentAdapter() {
    }

    public interface PaymentProcessor {
        String charge(String customerId, double amountUsd);
    }

    public static final class LegacyBankGateway {
        public String submitCentsTransaction(String accountCode, long cents) {
            return "LEGACY_OK:" + accountCode + ":" + cents;
        }
    }

    public static final class LegacyBankAdapter implements PaymentProcessor {
        private final LegacyBankGateway gateway;

        public LegacyBankAdapter(LegacyBankGateway gateway) {
            this.gateway = gateway;
        }

        @Override
        public String charge(String customerId, double amountUsd) {
            if (amountUsd <= 0) {
                throw new IllegalArgumentException("Amount must be positive");
            }
            long cents = Math.round(amountUsd * 100.0);
            return gateway.submitCentsTransaction("CUST-" + customerId, cents);
        }
    }
}
