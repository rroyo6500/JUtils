package net.rroyo.jutils.utils.events;

import java.util.*;

public class Event {

    private static final Object DEFAULT_KEY = new Object();

    private final Object source;
    private final Object eventType;
    private final Map<Object, Object> data = new HashMap<>();


    public Event(Object source, Object eventType, Object... data) {
        this.source = source;
        this.eventType = eventType;
        this.data.putIfAbsent(DEFAULT_KEY, data);
    }

    public Event(Object source, Object eventType, EventData... data) {
        this.source = source;
        this.eventType = eventType;
        for (EventData ed : data) {
            this.data.putIfAbsent(ed.key(), ed.value());
        }
    }

    public Object getData() {
        return data.get(DEFAULT_KEY);
    }

    public Object getData(Object key) {
        return data.get(key);
    }

    public Object getEventType() {
        return eventType;
    }

    public Object getSource() {
        return source;
    }

    @Override
    public String toString() {
        return "Event{" +
                "source=" + source +
                ", eventType=" + eventType +
                ", data=" + data +
                '}';
    }
}
