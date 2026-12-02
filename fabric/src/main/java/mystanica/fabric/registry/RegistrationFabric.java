/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package mystanica.fabric.registry;

import mystanica.registry.Registration;
import mystanica.registry.RegistryEntry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;

import java.util.Map;

public final class RegistrationFabric {

    public static void registerAll() {
        for (Registration<?> registration : Registration.getRegistrations()) {
            registerRegistration(registration);
        }
    }

    @SuppressWarnings("unchecked")
    private static <T> void registerRegistration(Registration<T> registration) {
        ResourceKey<? extends Registry<T>> registryKey = registration.getRegistryKey();
        Registry<T> registry = (Registry<T>) BuiltInRegistries.REGISTRY.get(registryKey.location());

        for (Map.Entry<ResourceLocation, RegistryEntry<? extends T>> entry : registration.getEntries().entrySet()) {
            registerEntry(registry, entry.getKey(), entry.getValue());
        }
    }

    private static <T> void registerEntry(Registry<T> registry, ResourceLocation id, RegistryEntry<? extends T> entry) {
        Registry.register(registry, id, entry.get());
    }

}