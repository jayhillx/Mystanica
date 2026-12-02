/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package mystanica.event.client;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.LayerDefinition;

import java.util.function.BiConsumer;

public class EntityModelEventRegistry {
    private final BiConsumer<ModelLayerLocation, ModelLayerFactory> registry;

    public EntityModelEventRegistry(BiConsumer<ModelLayerLocation, ModelLayerFactory> registry) {
        this.registry = registry;
    }

    public void accept(ModelLayerLocation layer, ModelLayerFactory definition) {
        this.registry.accept(layer, definition);
    }

    @FunctionalInterface
    public interface ModelLayerFactory {
        LayerDefinition create();
    }

}