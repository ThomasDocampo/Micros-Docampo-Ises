package structure.generic;

import exception.EmptyStructureException;
import structure.genericNodes.GenericDictionaryNode;

public class DynamicGenericSimpleDictionaryADT<K, V> implements GenericSimpleDictionaryADT<K, V> {

    private GenericDictionaryNode<K, V> first;

    @Override
    public void add(K key, V value) {
        if (this.first == null) {
            this.first = new GenericDictionaryNode<>(key, value, null);
            return;
        }

        GenericDictionaryNode<K, V> aux = this.first;
        while (aux != null) {
            if (aux.getKey().equals(key)) {
                aux.setValue(value);
                return;
            }
            if (aux.getNext() == null) break;
            aux = aux.getNext();
        }

        aux.setNext(new GenericDictionaryNode<>(key, value, null));
    }

    @Override
    public void remove(K key) {
        if (this.first == null) return;

        if (this.first.getKey().equals(key)) {
            this.first = this.first.getNext();
            return;
        }

        GenericDictionaryNode<K, V> prev = this.first;
        GenericDictionaryNode<K, V> current = this.first.getNext();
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
    public V get(K key) {
        if (this.isEmpty()) throw new EmptyStructureException("No se puede obtener un valor de un diccionario vacío");

        GenericDictionaryNode<K, V> aux = this.first;
        while (aux != null) {
            if (aux.getKey().equals(key)) return aux.getValue();
            aux = aux.getNext();
        }
        return null;
    }

    @Override
    public GenericSetADT<K> getKeys() {
        GenericSetADT<K> keys = new DynamicGenericSetADT<>();
        GenericDictionaryNode<K, V> aux = this.first;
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
