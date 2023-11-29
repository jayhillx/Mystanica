package com.mystanica.common.block.state;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nonnull;

public class MystSignBlockEntity extends SignBlockEntity {
    private final BlockEntityType<?> blockEntity;

    public MystSignBlockEntity(BlockEntityType<?> blockEntity, BlockPos pos, BlockState state) {
        super(pos, state);
        this.blockEntity = blockEntity;
    }

    @Nonnull
    public BlockEntityType<?> getType() {
        return this.blockEntity;
    }

}