package net.rroyo.jutils.events;

import net.rroyo.jutils.utils.bbdd.SQLData;
import net.rroyo.jutils.utils.events.Event;

public class SQLEvent extends Event<SQLData<?>> {

    public enum SQLEventTypes {
        EXECUTE, QUERY, UPDATE
    }

    public SQLEvent(Object source, Object eventType, SQLData<?>... data) {
        super(source, eventType, data);
    }
}
