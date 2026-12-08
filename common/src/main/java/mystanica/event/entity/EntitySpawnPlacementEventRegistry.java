/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package mystanica.event.entity;

import mystanica.event.Event;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.levelgen.Heightmap;

public class EntitySpawnPlacementEventRegistry<T extends Mob> extends Event {
    private final Registry<T> registry;

    public EntitySpawnPlacementEventRegistry(Registry<T> registry) {
        this.registry = registry;
    }

    public void accept(EntityType<T> entity, SpawnPlacements.Type placementType, Heightmap.Types heightmap, SpawnPlacements.SpawnPredicate<T> predicate) {
        this.registry.accept(entity, placementType, heightmap, predicate);
    }

    @FunctionalInterface
    public interface Registry<T extends Mob> {
        void accept(EntityType<T> entity, SpawnPlacements.Type placementType, Heightmap.Types heightmap, SpawnPlacements.SpawnPredicate<T> predicate);
    }

}