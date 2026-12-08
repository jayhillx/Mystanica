/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package mystanica.event;

import net.jodah.typetools.TypeResolver;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;

/**
 * Mini version of forge's EventBus, essentially able to add a listener or fire an event.
 */
public class EventHandler {
    private static final Map<Class<? extends Event>, List<EventListener>> listeners = new HashMap<>();
    private static final Object lock = new Object();

    public static <T extends Event> void accept(T event) {
        var eventListeners = listeners.get(event.getClass());
        if (eventListeners == null) {
            return;
        }

        for (EventListener listener : eventListeners) {
            listener.accept(event);

            if (event.isCancellable() && event.isCancelled()) {
                break;
            }
        }
    }

    public static <T extends Event> void addListener(Consumer<T> listener) {
        Class<T> eventClass = resolveEventClass(listener);

        synchronized (lock) {
            listeners.computeIfAbsent(eventClass, (event) ->
                    new CopyOnWriteArrayList<>()).add((event) -> listener.accept(eventClass.cast(event))
            );
        }
    }

    @SuppressWarnings("unchecked")
    private static <T extends Event> Class<T> resolveEventClass(Consumer<T> listener) {
        return (Class<T>) TypeResolver.resolveRawArgument(Consumer.class, listener.getClass());
    }

}