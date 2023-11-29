package com.mystanica;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fml.common.Mod;

@Mod("mystanica")
public class Mystanica {

    /** @param <T> given registry, i.e. Registries.BIOMES. */
    public static <T> ResourceKey<T> createKey(ResourceKey<Registry<T>> registry, String modId, String path) {
        return ResourceKey.create(registry, new ResourceLocation(modId, path));
    }

}