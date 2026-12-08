/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package mystanica.registry;

import net.minecraft.resources.ResourceLocation;

import java.util.Objects;
import java.util.function.Supplier;

/**
 * This class is essentially a registry object simplified that functions cross-platform.
 *
 * @param <T> Of type like Block or BlockEntityType<>.
 */
public final class RegistryEntry<T> implements Supplier<T> {
    private final ResourceLocation id;
    private final Supplier<? extends T> factory;
    private T value;

    public RegistryEntry(ResourceLocation id, Supplier<? extends T> factory) {
        this.id = Objects.requireNonNull(id, "RegistryEntry id cannot be null.");
        this.factory = Objects.requireNonNull(factory);
    }

    public ResourceLocation getId() {
        return this.id;
    }

    /**
     * @return The registered value.
     * @throws IllegalStateException If this registry entry has not been bound yet.
     */
    @Override
    public T get() {
        if (this.value == null) {
            this.value = Objects.requireNonNull(this.factory.get(), "Registry entry '" + this.id + "' returned null.");
        }

        return this.value;
    }

    public boolean isInitialized() {
        return this.value != null;
    }

}