/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package mystanica.forge.registry;

import mystanica.Mystanica;
import mystanica.event.EventHandler;
import mystanica.event.client.*;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.core.particles.ParticleType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Mystanica.modId, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientRegistriesForge {

    @SubscribeEvent
    public static void registerEntityModels(EntityRenderersEvent.RegisterLayerDefinitions event) {
        EventHandler.accept(new EntityModelEventRegistry((layer, provider) ->
                event.registerLayerDefinition(layer, provider::create))
        );
    }

    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        EventHandler.accept(new EntityRendererEventRegistry(event::registerEntityRenderer));
    }

    @SubscribeEvent
    public static void registerBlockColors(RegisterColorHandlersEvent.Block event) {
        EventHandler.accept(new BlockColorEventRegistry(event::register));
    }

    @SubscribeEvent
    public static void registerItemColors(RegisterColorHandlersEvent.Item event) {
        EventHandler.accept(new ItemColorEventRegistry(event::register));
    }

    @SubscribeEvent
    public static void registerParticleTypes(RegisterParticleProvidersEvent event) {
        EventHandler.accept(new ParticleTypeEventRegistry<>((type, registration) ->
                event.registerSpriteSet(type, registration::create)
        ));
    }

}