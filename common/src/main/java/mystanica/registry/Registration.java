/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package mystanica.registry;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;

import java.util.*;
import java.util.function.Supplier;


/**
 * This is essentially my own version of forge's DeferredRegistry & RegistryObjects.
 * <T>
 */
public final class Registration<T> {
    /// ALL the registries that are used and to be registered.
    private static final List<Registration<?>> REGISTRATIONS = new ArrayList<>();
    private final ResourceKey<? extends Registry<T>> registryKey;
    private final String modId;
    /// The entries in a given registry. (i.e. "mysticsbiomes:block/strawberry_planks")
    private final Map<ResourceLocation, RegistryEntry<? extends T>> entries = new LinkedHashMap<>();

    private Registration(ResourceKey<? extends Registry<T>> registryKey, String modId) {
        this.registryKey = registryKey;
        this.modId = modId;
    }

    public static <T> Registration<T> create(ResourceKey<? extends Registry<T>> registryKey, String modId) {
        Registration<T> registration = new Registration<>(registryKey, modId);
        REGISTRATIONS.add(registration);
        return registration;
    }

    public static List<Registration<?>> getRegistrations() {
        return Collections.unmodifiableList(REGISTRATIONS);
    }

    public ResourceKey<? extends Registry<T>> getRegistryKey() {
        return this.registryKey;
    }

    /**
     * This registers the entry under a provided registry, being {@link T}
     *
     * @param name The name of what the registry entry will be.
     * @param supplier A supplier of the object that will be registered.
     * @param <I> The type of object being registered. (i.e. Block or EntityType<?>)
     * @return The RegistryEntry for the object being registered.
     */
    public <I extends T> RegistryEntry<I> register(String name, Supplier<? extends I> supplier) {
        ResourceLocation id = ResourceLocation.tryBuild(this.modId, name);

        if (this.entries.containsKey(id)) {
            throw new IllegalStateException("Duplicate registration: " + id);
        }

        RegistryEntry<I> entry = new RegistryEntry<>(id, supplier);
        this.entries.put(id, entry);
        return entry;
    }

    public Map<ResourceLocation, RegistryEntry<? extends T>> getEntries() {
        return Collections.unmodifiableMap(this.entries);
    }

}