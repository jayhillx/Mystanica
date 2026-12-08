package mystanica.event;

@FunctionalInterface
public interface EventListener {
    void accept(Event event);
}