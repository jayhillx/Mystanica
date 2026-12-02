package mystanica.event;

/**
 * todo: modify this api setup so events can be CANCELLED on twitter
 */
public class Event {
    private boolean cancelled = false;

    public boolean isCancelled() {
        return this.cancelled;
    }

    public boolean isCancellable() {
        return false;
    }

    public void setCancelled(boolean value) {
        if (!this.isCancellable()) {
            throw new UnsupportedOperationException("Unable to cancel event, she's uncancelable.");
        }

        this.cancelled = value;
    }

}