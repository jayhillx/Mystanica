package mystanica.event.player;

import mystanica.event.Event;
import net.minecraft.world.entity.player.Player;

public class PlayerEvent extends Event {
    protected final Player player;

    public PlayerEvent(Player player) {
        this.player = player;
    }

    public Player getPlayer() {
        return this.player;
    }

}