package net.rroyo.jutils.utils.events;

import java.util.*;

public class Event<V> {

    private final Object source;
    private final Object eventType;
    private final List<V> values;
    private final Map<Object, V> keyedData;

    @SafeVarargs
    public Event(Object source, Object eventType, V... data) {
        this.source = source;
        this.eventType = eventType;
        this.values = (data != null)
                ? List.of(data)
                : Collections.emptyList();
        this.keyedData = Collections.emptyMap();
    }

    @SafeVarargs
    public Event(Object source, Object eventType, EventData<V>... data) {
        this.source = source;
        this.eventType = eventType;
        this.values = Collections.emptyList();
        Map<Object, V> map = new HashMap<>();
        if (data != null) {
            for (EventData<V> ed : data) {
                map.putIfAbsent(ed.key(), ed.value());
            }
        }
        this.keyedData = Collections.unmodifiableMap(map);
    }

    public V getData() {
        return values.isEmpty() ? null : values.get(0);
    }

    public List<V> getAllData() {
        return values;
    }

    public V getData(Object key) {
        return keyedData.get(key);
    }

    public Object getEventType() {
        return eventType;
    }

    public Object getSource() {
        return source;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{" +
                "source=" + source +
                ", eventType=" + eventType +
                ", values=" + values +
                ", keyedData=" + keyedData +
                '}';
    }
}