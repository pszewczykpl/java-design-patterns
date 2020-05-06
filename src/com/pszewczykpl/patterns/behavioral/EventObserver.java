package com.pszewczykpl.patterns.behavioral;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Observer pattern implemented as a topic-based EventBus.
 */
public final class EventObserver {

    private EventObserver() {
    }

    public interface EventListener {
        void onEvent(String topic, String payload);
    }

    public static final class EventBus {
        private final Map<String, List<EventListener>> subscribers = new HashMap<>();

        public void subscribe(String topic, EventListener listener) {
            subscribers.computeIfAbsent(topic, k -> new ArrayList<>()).add(listener);
        }

        public void unsubscribe(String topic, EventListener listener) {
            List<EventListener> list = subscribers.get(topic);
            if (list != null) {
                list.remove(listener);
            }
        }

        public void publish(String topic, String payload) {
            List<EventListener> list = subscribers.get(topic);
            if (list == null) {
                return;
            }
            for (EventListener listener : new ArrayList<>(list)) {
                listener.onEvent(topic, payload);
            }
        }
    }

    public static final class AuditLogListener implements EventListener {
        private final List<String> entries = new ArrayList<>();

        @Override
        public void onEvent(String topic, String payload) {
            entries.add(topic + ":" + payload);
        }

        public List<String> getEntries() {
            return Collections.unmodifiableList(entries);
        }
    }
}
