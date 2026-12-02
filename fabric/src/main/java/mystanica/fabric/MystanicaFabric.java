package mystanica.fabric;

import mystanica.Mystanica;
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

    }

    @Override
    public void onInitializeClient() {

    }

}