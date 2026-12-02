/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package mystanica.forge.registry;

import mystanica.Mystanica;
import mystanica.registry.Registration;
import mystanica.registry.RegistryEntry;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegisterEvent;

import java.util.Map;

@Mod.EventBusSubscriber(modid = Mystanica.modId, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class RegistrationForge {

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void registerAll(RegisterEvent event) {
        for (Registration<?> registration : Registration.getRegistrations()) {
            registerRegistration(event, registration);
        }
    }

    private static <T> void registerRegistration(RegisterEvent event, Registration<T> registration) {
        if (!event.getRegistryKey().equals(registration.getRegistryKey())) {
            return;
        }

        for (Map.Entry<ResourceLocation, RegistryEntry<? extends T>> entry : registration.getEntries().entrySet()) {
            registerEntry(event, registration.getRegistryKey(), entry.getKey(), entry.getValue());
        }
    }

    private static <T> void registerEntry(RegisterEvent event, ResourceKey<? extends Registry<T>> registryKey, ResourceLocation id, RegistryEntry<? extends T> entry) {
        event.register(registryKey, id, entry::get);
    }

}