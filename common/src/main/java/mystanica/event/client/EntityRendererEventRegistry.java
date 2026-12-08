/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package mystanica.event.client;

import mystanica.event.Event;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;

public class EntityRendererEventRegistry extends Event {
    private final Registry registry;

    public EntityRendererEventRegistry(Registry registry) {
        this.registry = registry;
    }

    public <T extends Entity> void accept(EntityType<? extends T> entity, EntityRendererProvider<? super T> renderer) {
        this.registry.accept(entity, renderer);
    }

    @FunctionalInterface
    public interface Registry {
        <T extends Entity> void accept(EntityType<? extends T> entity, EntityRendererProvider<? super T> renderer);
    }

}