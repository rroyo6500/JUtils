package net.rroyo.jutils.utils.events;

import net.rroyo.jutils.interfaces.events.EventListener;

import java.util.*;

public final class EventHandler {

    private static final Map<Class<? extends Event<?>>, List<EventListener<?>>> LISTENERS = new HashMap<>();

    private EventHandler() {}

    public static <E extends Event<?>> boolean isRegistered(Class<E> eventClass) {
        return LISTENERS.containsKey(eventClass);
    }

    public static <E extends Event<?>> void register(Class<E> eventClass) {
        LISTENERS.putIfAbsent(eventClass, new ArrayList<>());
    }

    public static <E extends Event<?>> void subscribe(Class<E> eventClass, EventListener<E> listener) {
        LISTENERS.computeIfAbsent(eventClass, k -> new ArrayList<>()).add(listener);
    }

    public static <E extends Event<?>> void subscribe(Class<E> eventClass, Object eventType, EventListener<E> listener) {
        subscribe(eventClass, event -> {
            if (Objects.equals(event.getEventType(), eventType)) {
                listener.onEvent(event);
            }
        });
    }

    @SuppressWarnings("unchecked")
    public static <E extends Event<?>> void send(E event) {
        if (event == null) return;

        List<EventListener<?>> listeners = LISTENERS.get(event.getClass());
        if (listeners == null || listeners.isEmpty()) return;

        for (EventListener<?> listener : List.copyOf(listeners)) {
            ((EventListener<E>) listener).onEvent(event);
        }
    }
}