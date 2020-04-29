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

    public static final class PercentageDiscountStrategy implements DiscountStrategy {
        private final double percent;

        public PercentageDiscountStrategy(double percent) {
            if (percent < 0.0 || percent > 100.0) {
                throw new IllegalArgumentException("Percent must be between 0 and 100");
            }
            this.percent = percent;
        }

        @Override
        public double apply(double subtotal) {
            return subtotal * (1.0 - (percent / 100.0));
        }
    }
}
