package structure.generic;

import exception.EmptyStructureException;
import structure.genericNodes.GenericNode;
import structure.genericNodes.GenericMultipleEntryNode;
import java.util.ArrayList;
import java.util.List;

public class DynamicGenericMultipleDictionaryADT<K, V> implements GenericMultipleDictionaryADT<K, V> {

    private GenericMultipleEntryNode<K, V> first;

    private GenericMultipleEntryNode<K, V> findEntry(K key) {
        GenericMultipleEntryNode<K, V> aux = this.first;
        while (aux != null) {
            if (aux.getKey().equals(key)) return aux;
            aux = aux.getNext();
        }
        return null;
    }

    @Override
    public void add(K key, V value) {
        GenericMultipleEntryNode<K, V> entry = findEntry(key);
        if (entry != null) {
            entry.setFirstValue(new GenericNode<>(value, entry.getFirstValue()));
            entry.setCount(entry.getCount() + 1);
            return;
        }

        if (this.first == null) {
            this.first = new GenericMultipleEntryNode<>(key, new GenericNode<>(value, null), 1, null);
            return;
        }

        GenericMultipleEntryNode<K, V> aux = this.first;
        while (aux.getNext() != null) {
            aux = aux.getNext();
        }
        aux.setNext(new GenericMultipleEntryNode<>(key, new GenericNode<>(value, null), 1, null));
    }

    @Override
    public void remove(K key) {
        if (this.first == null) return;

        if (this.first.getKey().equals(key)) {
            this.first = this.first.getNext();
            return;
        }

        GenericMultipleEntryNode<K, V> prev = this.first;
        GenericMultipleEntryNode<K, V> current = this.first.getNext();
        while (current != null) {
            if (current.getKey().equals(key)) {
                prev.setNext(current.getNext());
                return;
            }
            prev = current;
            current = current.getNext();
        }
    }

    @Override
    public void remove(K key, V value) {
        GenericMultipleEntryNode<K, V> entry = findEntry(key);
        if (entry == null || entry.getFirstValue() == null) return;

        if (entry.getFirstValue().getValue().equals(value)) {
            entry.setFirstValue(entry.getFirstValue().getNext());
            entry.setCount(entry.getCount() - 1);
            if (entry.getCount() == 0) remove(key);
            return;
        }

        GenericNode<V> prev = entry.getFirstValue();
        GenericNode<V> current = entry.getFirstValue().getNext();
        while (current != null) {
            if (current.getValue().equals(value)) {
                prev.setNext(current.getNext());
                entry.setCount(entry.getCount() - 1);
                if (entry.getCount() == 0) remove(key);
                return;
            }
            prev = current;
            current = current.getNext();
        }
    }

    @Override
    public List<V> get(K key) {
        if (this.isEmpty()) throw new EmptyStructureException("No se puede obtener un valor de un diccionario vacío");
        List<V> result = new ArrayList<>();
        GenericMultipleEntryNode<K, V> entry = findEntry(key);
        if (entry == null) return result;
        GenericNode<V> aux = entry.getFirstValue();
        while (aux != null) {
            result.add(aux.getValue());
            aux = aux.getNext();
        }
        return result;
    }

    @Override
    public GenericSetADT<K> getKeys() {
        GenericSetADT<K> keys = new DynamicGenericSetADT<>();
        GenericMultipleEntryNode<K, V> aux = this.first;
        while (aux != null) {
            keys.add(aux.getKey());
            aux = aux.getNext();
        }
        return keys;
    }

    @Override
    public boolean isEmpty() {
        return this.first == null;
    }
}
