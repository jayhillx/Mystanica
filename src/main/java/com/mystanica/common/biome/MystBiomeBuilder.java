package com.mystanica.common.biome;

import net.minecraft.util.Mth;
import net.minecraft.world.level.biome.*;

public class MystBiomeBuilder {

    private static int calculateSkyColor(float temperature) {
        float $$1 = temperature / 3.0F;
        $$1 = Mth.clamp($$1, -1.0F, 1.0F);

        return Mth.hsvToRgb(0.62222224F - $$1 * 0.05F, 0.5F + $$1 * 0.1F, 1.0F);
    }

    public static Biome biome(float temperature, float downfall, int waterColor, int waterFogColor, int fogColor, MobSpawnSettings.Builder mobSpawns, BiomeGenerationSettings.Builder generation) {
        return (new Biome.BiomeBuilder()).hasPrecipitation(true).temperature(temperature).downfall(downfall).specialEffects((new BiomeSpecialEffects.Builder()).waterColor(waterColor).waterFogColor(waterFogColor).fogColor(fogColor).skyColor(calculateSkyColor(temperature)).ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS).build()).mobSpawnSettings(mobSpawns.build()).generationSettings(generation.build()).build();
    }

    /** @return builder with specified grass, foliage, sky, fog, water & water fog color. */
    public static Biome biome(float temperature, float downfall, int waterColor, int waterFogColor, int fogColor, int grassColor, int foliageColor, MobSpawnSettings.Builder mobSpawns, BiomeGenerationSettings.Builder generation) {
        return (new Biome.BiomeBuilder()).hasPrecipitation(true).temperature(temperature).downfall(downfall).specialEffects((new BiomeSpecialEffects.Builder()).waterColor(waterColor).waterFogColor(waterFogColor).fogColor(fogColor).grassColorOverride(grassColor).foliageColorOverride(foliageColor).skyColor(calculateSkyColor(temperature)).ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS).build()).mobSpawnSettings(mobSpawns.build()).generationSettings(generation.build()).build();
    }

}