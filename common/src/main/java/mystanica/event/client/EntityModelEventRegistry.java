/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package mystanica.event.client;

import mystanica.client.entity.renderer.layer.ModelLayerProvider;
import mystanica.event.Event;
import net.minecraft.client.model.geom.ModelLayerLocation;

import java.util.function.BiConsumer;

public class EntityModelEventRegistry extends Event {
    private final BiConsumer<ModelLayerLocation, ModelLayerProvider> registry;

    public EntityModelEventRegistry(BiConsumer<ModelLayerLocation, ModelLayerProvider> registry) {
        this.registry = registry;
    }

    public void accept(ModelLayerLocation layer, ModelLayerProvider definition) {
        this.registry.accept(layer, definition);
    }

}