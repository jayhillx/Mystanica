package com.mystanica.common.block;

import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.grower.AbstractTreeGrower;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;

public class MystSaplingBlock extends SaplingBlock {

    public MystSaplingBlock(TreeGrower grower, Properties properties) {
        super(grower, properties);
    }

    public static class TreeGrower extends AbstractTreeGrower {
        private final ResourceKey<ConfiguredFeature<?, ?>> feature;

        public TreeGrower(ResourceKey<ConfiguredFeature<?, ?>> feature) {
            this.feature = feature;
        }

        protected ResourceKey<ConfiguredFeature<?, ?>> getConfiguredFeature(RandomSource source, boolean fancy) {
            return this.feature;
        }
    }

}