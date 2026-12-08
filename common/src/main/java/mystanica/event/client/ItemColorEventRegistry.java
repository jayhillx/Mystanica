/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package mystanica.event.client;

import mystanica.event.Event;
import net.minecraft.client.color.item.ItemColor;
import net.minecraft.world.level.ItemLike;

import java.util.function.BiConsumer;

public class ItemColorEventRegistry extends Event {
    private final BiConsumer<ItemColor, ItemLike[]> registry;

    public ItemColorEventRegistry(BiConsumer<ItemColor, ItemLike[]> registry) {
        this.registry = registry;
    }

    public void accept(ItemColor color, ItemLike... items) {
        this.registry.accept(color, items);
    }

}