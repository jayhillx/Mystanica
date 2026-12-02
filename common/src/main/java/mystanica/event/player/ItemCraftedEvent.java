package mystanica.event.player;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class ItemCraftedEvent extends PlayerEvent {
    @NotNull
    private final ItemStack crafted;
    private final Container container;

    public ItemCraftedEvent(Player player, @NotNull ItemStack crafted, Container container) {
        super(player);
        this.crafted = crafted;
        this.container = container;
    }

    @NotNull
    public ItemStack getCrafted() {
        return this.crafted;
    }

    public Container getInventory() {
        return this.container;
    }

}