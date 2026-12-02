/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package mystanica.event.client;

import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;

public class EntityRendererEventRegistry {
    private final Registry registry;

    public EntityRendererEventRegistry(Registry registry) {
        this.registry = registry;
    }

    public <T extends Entity> void accept(EntityType<? extends T> entity, EntityRendererFactory<? super T> factory) {
        this.registry.register(entity, factory);
    }

    @FunctionalInterface
    public interface Registry {
        <T extends Entity> void register(EntityType<? extends T> entity, EntityRendererFactory<? super T> factory);
    }

    @FunctionalInterface
    public interface EntityRendererFactory<T extends Entity> {
        EntityRenderer<? extends T> create(EntityRendererProvider.Context context);
    }

}