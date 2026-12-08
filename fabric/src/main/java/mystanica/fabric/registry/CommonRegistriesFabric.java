package mystanica.fabric.registry;

import mystanica.event.EventHandler;
import mystanica.event.entity.EntityAttributeEventRegistry;
import mystanica.event.entity.EntitySpawnPlacementEventRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.world.entity.SpawnPlacements;

public class CommonRegistriesFabric {

    public static void registerEntityAttributes() {
        EventHandler.accept(new EntityAttributeEventRegistry((entity, builder) ->
                FabricDefaultAttributeRegistry.register(entity, builder.get()))
        );
    }

    public static void registerEntitySpawnPlacements() {
        EventHandler.accept(new EntitySpawnPlacementEventRegistry<>(SpawnPlacements::register));
    }

}