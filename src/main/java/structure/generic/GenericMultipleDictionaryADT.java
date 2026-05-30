package structure.generic;

import java.util.List;

public interface GenericMultipleDictionaryADT<K, V> {
    void add(K key, V value);
    void remove(K key);
    void remove(K key, V value);
    List<V> get(K key);
    GenericSetADT<K> getKeys();
    boolean isEmpty();
}
