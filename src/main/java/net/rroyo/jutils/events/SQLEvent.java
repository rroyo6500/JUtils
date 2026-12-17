package net.rroyo.jutils.events;

import net.rroyo.jutils.utils.events.Event;

public class SQLEvent<V> extends Event<V> {

    public enum SQLEventTypes {
        EXECUTE, QUERY, UPDATE
    }

    @SafeVarargs
    public SQLEvent(Object source, Object eventType, V... data) {
        super(source, eventType, data);
    }
}
