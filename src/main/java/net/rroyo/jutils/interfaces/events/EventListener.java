package net.rroyo.jutils.interfaces.events;

import net.rroyo.jutils.utils.events.Event;

public interface EventListener <E extends Event<?>> {
    void onEvent(E e);
}
