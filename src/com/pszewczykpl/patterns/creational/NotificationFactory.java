package com.pszewczykpl.patterns.creational;

/**
 * Factory Method pattern for creating channel-specific Notification instances.
 */
public abstract class NotificationFactory {

    public interface Notification {
        String channel();
        String send(String recipient, String message);
    }

    public static final class EmailNotification implements Notification {
        @Override
        public String channel() {
            return "EMAIL";
        }

        @Override
        public String send(String recipient, String message) {
            return "[EMAIL] To: " + recipient + " | Body: " + message;
        }
    }

    public static final class SmsNotification implements Notification {
        @Override
        public String channel() {
            return "SMS";
        }

        @Override
        public String send(String recipient, String message) {
            return "[SMS] To: " + recipient + " | Text: " + message;
        }
    }

    public abstract Notification createNotification();

    public String dispatch(String recipient, String message) {
        Notification notification = createNotification();
        return notification.send(recipient, message);
    }

    public static final class EmailFactory extends NotificationFactory {
        @Override
        public Notification createNotification() {
            return new EmailNotification();
        }
    }

    public static final class SmsFactory extends NotificationFactory {
        @Override
        public Notification createNotification() {
            return new SmsNotification();
        }
    }
}
