package com.pszewczykpl.patterns.behavioral;

/**
 * Strategy pattern allowing interchangeable discount calculations at runtime.
 */
public final class PricingStrategy {

    private PricingStrategy() {
    }

    public interface DiscountStrategy {
        double apply(double subtotal);
    }

    public static final class NoDiscountStrategy implements DiscountStrategy {
        @Override
        public double apply(double subtotal) {
            return subtotal;
        }
    }
}
