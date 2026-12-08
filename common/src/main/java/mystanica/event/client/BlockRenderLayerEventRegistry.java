/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package mystanica.event.client;

import mystanica.event.Event;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.block.Block;

import java.util.function.BiConsumer;

public class BlockRenderLayerEventRegistry extends Event {
    private final BiConsumer<Block, RenderType> registry;

    public BlockRenderLayerEventRegistry(BiConsumer<Block, RenderType> registry) {
        this.registry = registry;
    }

    public void accept(Block block, RenderType layer) {
        this.registry.accept(block, layer);
    }

}