/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package mystanica.fabric.registry;

import mystanica.event.EventHandler;
import mystanica.event.client.*;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

@Environment(EnvType.CLIENT)
public class ClientRegistriesFabric {

    public static void registerEntityModels() {
        EventHandler.accept(new EntityModelEventRegistry((layer, provider) ->
                EntityModelLayerRegistry.registerModelLayer(layer, provider::create))
        );
    }
    public static void registerEntityRenderers() {
        EventHandler.accept(new EntityRendererEventRegistry(EntityRendererRegistry::register));
    }

    public static void registerBlockRenderLayers() {
        EventHandler.accept(new BlockRenderLayerEventRegistry(BlockRenderLayerMap.INSTANCE::putBlock));
    }

    public static void registerBlockColors() {
        EventHandler.accept(new BlockColorEventRegistry(ColorProviderRegistry.BLOCK::register));
    }

    public static void registerItemColors() {
        EventHandler.accept(new ItemColorEventRegistry(ColorProviderRegistry.ITEM::register));
    }

    public static void registerParticleTypes() {
        EventHandler.accept(new ParticleTypeEventRegistry<>((type, registration) ->
                ParticleFactoryRegistry.getInstance().register(type, registration::create)
        ));
    }

}