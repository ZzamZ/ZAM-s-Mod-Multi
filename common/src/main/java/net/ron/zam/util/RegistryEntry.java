package net.ron.zam.util;

import java.util.Objects;
import java.util.function.Supplier;

public final class RegistryEntry<T> implements Supplier<T> {
    private final Supplier<? extends T> value;

    private RegistryEntry(Supplier<? extends T> value) {
        this.value = value;
    }

    public static <T> RegistryEntry<T> of(Supplier<? extends T> value) {
        return new RegistryEntry<>(value);
    }

    @Override
    public T get() {
        return Objects.requireNonNull(value.get(), "Registry entry was accessed before registration completed");
    }
}
