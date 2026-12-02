/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package mystanica.event.client;

import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;

public class ParticleTypeEventRegistry {
    private final Registry registry;

    public ParticleTypeEventRegistry(Registry registry) {
        this.registry = registry;
    }

    public <T extends ParticleOptions> void accept(ParticleType<T> particleType, EntityRendererFactory<T> factory) {
        this.registry.register(particleType, factory);
    }

    @FunctionalInterface
    public interface Registry {
        <T extends ParticleOptions> void register(ParticleType<T> particleType, EntityRendererFactory<T> factory);
    }

    @FunctionalInterface
    public interface EntityRendererFactory<T extends ParticleOptions> {
        ParticleProvider<T> create(SpriteSet sprites);
    }

}