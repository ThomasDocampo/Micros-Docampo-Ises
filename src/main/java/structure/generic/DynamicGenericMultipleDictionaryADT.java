package structure.generic;

import exception.EmptyStructureException;
import java.util.ArrayList;
import java.util.List;

public class DynamicGenericMultipleDictionaryADT<K, V> implements GenericMultipleDictionaryADT<K, V> {

    private static class ValueNode<V> {
        V value;
        ValueNode<V> next;
        ValueNode(V value, ValueNode<V> next) {
            this.value = value;
            this.next = next;
        }
    }

    private static class EntryNode<K, V> {
        K key;
        ValueNode<V> values;
        int count;
        EntryNode<K, V> next;
        EntryNode(K key) {
            this.key = key;
        }
    }

    private EntryNode<K, V> first;

    private EntryNode<K, V> findEntry(K key) {
        EntryNode<K, V> aux = first;
        while (aux != null) {
            if (aux.key.equals(key)) return aux;
            aux = aux.next;
        }
        return null;
    }

    @Override
    public void add(K key, V value) {
        EntryNode<K, V> entry = findEntry(key);
        if (entry != null) {
            entry.values = new ValueNode<>(value, entry.values);
            entry.count++;
            return;
        }
        EntryNode<K, V> newEntry = new EntryNode<>(key);
        newEntry.values = new ValueNode<>(value, null);
        newEntry.count = 1;
        newEntry.next = first;
        first = newEntry;
    }

    @Override
    public void remove(K key) {
        if (isEmpty()) return;
        if (first.key.equals(key)) {
            first = first.next;
            return;
        }
        EntryNode<K, V> prev = first;
        EntryNode<K, V> current = first.next;
        while (current != null) {
            if (current.key.equals(key)) {
                prev.next = current.next;
                return;
            }
            prev = current;
            current = current.next;
        }
    }

    @Override
    public void remove(K key, V value) {
        EntryNode<K, V> entry = findEntry(key);
        if (entry == null) return;
        if (entry.values == null) return;
        if (entry.values.value.equals(value)) {
            entry.values = entry.values.next;
            entry.count--;
            if (entry.count == 0) remove(key);
            return;
        }
        ValueNode<V> prev = entry.values;
        ValueNode<V> current = entry.values.next;
        while (current != null) {
            if (current.value.equals(value)) {
                prev.next = current.next;
                entry.count--;
                if (entry.count == 0) remove(key);
                return;
            }
            prev = current;
            current = current.next;
        }
    }

    @Override
    public List<V> get(K key) {
        if (isEmpty()) throw new EmptyStructureException("Diccionario múltiple vacío");
        List<V> result = new ArrayList<>();
        EntryNode<K, V> entry = findEntry(key);
        if (entry == null) return result;
        ValueNode<V> aux = entry.values;
        while (aux != null) {
            result.add(aux.value);
            aux = aux.next;
        }
        return result;
    }

    @Override
    public GenericSetADT<K> getKeys() {
        GenericSetADT<K> keys = new DynamicGenericSetADT<>();
        EntryNode<K, V> aux = first;
        while (aux != null) {
            keys.add(aux.key);
            aux = aux.next;
        }
        return keys;
    }

    @Override
    public boolean isEmpty() {
        return first == null;
    }
}
