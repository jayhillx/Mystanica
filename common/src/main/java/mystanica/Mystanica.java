package mystanica;

import net.minecraft.resources.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Mystanica {
    public static final String modId = "mystanica";
    public static final Logger logger = LogManager.getLogger(modId);

    public static ResourceLocation modLoc(String path) {
        return ResourceLocation.tryBuild(modId, path);
    }

    public static void init() {

    }

    public static void setupCommon() {

    }

    public static void setupClient() {

    }
    
}