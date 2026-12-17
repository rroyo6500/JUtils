package net.rroyo.jutils.utils.bbdd;

public record SQLData<V>(V value) {
    @Override
    public String toString() {
        return "SQLData{" +
                "value=" + value +
                '}';
    }
}
