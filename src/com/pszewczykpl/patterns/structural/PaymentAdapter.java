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
}
