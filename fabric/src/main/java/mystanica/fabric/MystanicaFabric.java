package mystanica.fabric;

import mystanica.Mystanica;
import mystanica.fabric.registry.ClientRegistriesFabric;
import mystanica.fabric.registry.CommonRegistriesFabric;
import mystanica.fabric.registry.RegistrationFabric;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.ModInitializer;

public class MystanicaFabric implements ModInitializer, ClientModInitializer {

    @Override
    public void onInitialize() {
        Mystanica.init();
        RegistrationFabric.registerAll();

        this.onInitializeCommon();
    }

    public void onInitializeCommon() {
        CommonRegistriesFabric.registerEntityAttributes();
        CommonRegistriesFabric.registerEntitySpawnPlacements();
    }

    @Override
    public void onInitializeClient() {
        ClientRegistriesFabric.registerEntityModels();
        ClientRegistriesFabric.registerEntityRenderers();
        ClientRegistriesFabric.registerBlockRenderLayers();
        ClientRegistriesFabric.registerBlockColors();
        ClientRegistriesFabric.registerItemColors();
        ClientRegistriesFabric.registerParticleTypes();
    }

}