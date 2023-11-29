package com.mystanica.common.block;

import com.mystanica.common.block.state.MystHangingSignBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.WallHangingSignBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.WoodType;

public class MystWallHangingSignBlock extends WallHangingSignBlock {
    private final BlockEntityType<?> blockEntity;

    public MystWallHangingSignBlock(BlockEntityType<?> blockEntity, Properties properties, WoodType wood) {
        super(properties, wood);
        this.blockEntity = blockEntity;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new MystHangingSignBlockEntity(this.blockEntity, pos, state);
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        return this.blockEntity == type ? (BlockEntityTicker<T>) type : null;
    }

}