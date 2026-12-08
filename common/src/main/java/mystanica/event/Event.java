/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package mystanica.event;

/**
 * todo: modify this api setup so events can be CANCELLED on twitter
 */
public class Event {
    private boolean cancelled = false;

    public boolean isCancellable() {
        return false;
    }

    public boolean isCancelled() {
        return this.cancelled;
    }

    public void setCancelled(boolean value) {
        if (!this.isCancellable()) {
            throw new UnsupportedOperationException("This event is #uncancelable.");
        }

        this.cancelled = value;
    }

}