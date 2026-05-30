package structure.generic;

public interface GenericPriorityQueueADT<T> {
    T getElement();
    int getPriority();
    void add(T value, int priority);
    void remove();
    boolean isEmpty();
}
