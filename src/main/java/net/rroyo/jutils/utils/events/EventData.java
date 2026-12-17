package net.rroyo.jutils.utils.events;

public record EventData<V>(
        Object key,
        V value
) {
    public static <V> EventData<V> of(Object key, V value) {
        return new EventData<>(key, value);
    }
}