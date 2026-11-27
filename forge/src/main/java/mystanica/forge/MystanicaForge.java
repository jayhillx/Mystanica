package mystanica.forge;

import mystanica.Mystanica;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(Mystanica.modId)
public class MystanicaForge {

    public MystanicaForge(FMLJavaModLoadingContext context) {
        Mystanica.init();

        IEventBus bus = context.getModEventBus();
        bus.addListener(this::commonSetup);
        bus.addListener(this::clientSetup);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        Mystanica.setupCommon();
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        Mystanica.setupClient();
    }

}