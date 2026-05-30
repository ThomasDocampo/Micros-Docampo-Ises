package structure.generic;

public interface GenericSetADT<T> {
    boolean exist(T value);
    T choose();
    void add(T value);
    void remove(T value);
    boolean isEmpty();
}
