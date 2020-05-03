package com.pszewczykpl.patterns.creational;

/**
 * Factory Method pattern for creating channel-specific Notification instances.
 */
public abstract class NotificationFactory {

    public interface Notification {
        String channel();
        String send(String recipient, String message);
    }
}
