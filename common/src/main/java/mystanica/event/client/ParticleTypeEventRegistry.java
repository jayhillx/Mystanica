/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package mystanica.event.client;

import mystanica.event.Event;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;

import java.util.function.BiConsumer;

public class ParticleTypeEventRegistry<T extends ParticleOptions> extends Event {
    private final BiConsumer<ParticleType<T>, SpriteParticleRegistration<T>> registry;

    public ParticleTypeEventRegistry(BiConsumer<ParticleType<T>, SpriteParticleRegistration<T>> registry) {
        this.registry = registry;
    }

    public void accept(ParticleType<T> particleType, SpriteParticleRegistration<T> registration) {
        this.registry.accept(particleType, registration);
    }

    @FunctionalInterface
    public interface SpriteParticleRegistration<T extends ParticleOptions> {
        ParticleProvider<T> create(SpriteSet spriteSet);
    }

}