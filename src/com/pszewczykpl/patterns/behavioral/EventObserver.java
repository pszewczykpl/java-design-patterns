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
}
