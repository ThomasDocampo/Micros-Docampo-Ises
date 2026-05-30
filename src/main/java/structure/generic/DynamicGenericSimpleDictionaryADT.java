package structure.generic;

import exception.EmptyStructureException;

public class DynamicGenericSimpleDictionaryADT<K, V> implements GenericSimpleDictionaryADT<K, V> {

    private static class Node<K, V> {
        K key;
        V value;
        Node<K, V> next;
        Node(K key, V value, Node<K, V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private Node<K, V> first;

    @Override
    public void add(K key, V value) {
        Node<K, V> aux = first;
        while (aux != null) {
            if (aux.key.equals(key)) {
                aux.value = value;
                return;
            }
            aux = aux.next;
        }
        first = new Node<>(key, value, first);
    }

    @Override
    public void remove(K key) {
        if (isEmpty()) return;
        if (first.key.equals(key)) {
            first = first.next;
            return;
        }
        Node<K, V> prev = first;
        Node<K, V> current = first.next;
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
    public V get(K key) {
        if (isEmpty()) throw new EmptyStructureException("Diccionario vacío");
        Node<K, V> aux = first;
        while (aux != null) {
            if (aux.key.equals(key)) return aux.value;
            aux = aux.next;
        }
        return null;
    }

    @Override
    public GenericSetADT<K> getKeys() {
        GenericSetADT<K> keys = new DynamicGenericSetADT<>();
        Node<K, V> aux = first;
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
