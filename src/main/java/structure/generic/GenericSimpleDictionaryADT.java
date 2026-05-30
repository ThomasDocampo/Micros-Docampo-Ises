package structure.generic;

public interface GenericSimpleDictionaryADT<K, V> {
    void add(K key, V value);
    void remove(K key);
    V get(K key);
    GenericSetADT<K> getKeys();
    boolean isEmpty();
}
