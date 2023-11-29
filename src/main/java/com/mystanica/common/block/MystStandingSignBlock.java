package com.mystanica.common.block;

import com.mystanica.common.block.state.MystSignBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.StandingSignBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.WoodType;

public class MystStandingSignBlock extends StandingSignBlock {
    private final BlockEntityType<?> blockEntity;

    public MystStandingSignBlock(BlockEntityType<?> blockEntity, Properties properties, WoodType wood) {
        super(properties, wood);
        this.blockEntity = blockEntity;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new MystSignBlockEntity(this.blockEntity, pos, state);
    }

}