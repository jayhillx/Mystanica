package com.mystanica.common.block;

import com.mystanica.common.block.state.MystSignBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.WallSignBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.WoodType;

public class MystWallSignBlock extends WallSignBlock {
    private final BlockEntityType<?> blockEntity;

    public MystWallSignBlock(BlockEntityType<?> blockEntity, Properties properties, WoodType wood) {
        super(properties, wood);
        this.blockEntity = blockEntity;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new MystSignBlockEntity(this.blockEntity, pos, state);
    }

}