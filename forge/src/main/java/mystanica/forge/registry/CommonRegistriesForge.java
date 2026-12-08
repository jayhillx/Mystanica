package mystanica.forge.registry;

import mystanica.Mystanica;
import mystanica.event.EventHandler;
import mystanica.event.entity.EntityAttributeEventRegistry;
import mystanica.event.entity.EntitySpawnPlacementEventRegistry;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Mystanica.modId, bus = Mod.EventBusSubscriber.Bus.MOD)
public class CommonRegistriesForge {

    @SubscribeEvent
    public static void registerEntityAttributes(EntityAttributeCreationEvent event) {
        EventHandler.accept(new EntityAttributeEventRegistry((entity, builder) ->
                event.put(entity, builder.get().build()))
        );
    }

    @SubscribeEvent
    public static void registerEntitySpawnPlacements(SpawnPlacementRegisterEvent event) {
        EventHandler.accept(new EntitySpawnPlacementEventRegistry<>((entity, placementType, heightmap, predicate) ->
                event.register(entity, placementType, heightmap, predicate, SpawnPlacementRegisterEvent.Operation.REPLACE)
        ));
    }
    
}