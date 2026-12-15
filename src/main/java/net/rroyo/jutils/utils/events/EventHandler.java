package net.rroyo.jutils.utils.events;

import net.rroyo.jutils.interfaces.events.EventListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class EventHandler {

    private static final Map<Class<? extends Event>, List<EventListener>> LISTENERS = new HashMap<>();

    public static void register(Class<? extends Event> eventClass) {
        LISTENERS.putIfAbsent(eventClass, new ArrayList<>());
    }

    public static void subscribe(Class<? extends Event> eventClass, EventListener listener) {
        List<EventListener> l = LISTENERS.get(eventClass);
        if (l != null)
            l.add(listener);
        else {
            register(eventClass);
            LISTENERS.get(eventClass).add(listener);
        }
    }

    public static void subscribe(Class<? extends Event> eventClass, Object eventType, EventListener listener) {
        subscribe(eventClass, event -> {
            if (event.getEventType().equals(eventType)) {
                listener.onEvent(event);
            }
        });
    }

    public static void send(Class<? extends Event> eventClass, Object source, Object eventType, Object... data) {
        Event event = new Event(source, eventType, data);
        for (EventListener l : LISTENERS.get(eventClass)) {
            l.onEvent(event);
        }
    }

    public static void send(Class<? extends Event> eventClass, Object source, Object eventType, EventData... data) {
        Event event = new Event(source, eventType, data);
        for (EventListener l : LISTENERS.get(eventClass)) {
            l.onEvent(event);
        }
    }

}
