package structure.generic;

import exception.EmptyStructureException;
import java.util.Random;

public class DynamicGenericSetADT<T> implements GenericSetADT<T> {

    private static class Node<T> {
        T value;
        Node<T> next;
        Node(T value, Node<T> next) {
            this.value = value;
            this.next = next;
        }
    }

    private Node<T> first;
    private int count;
    private final Random random;

    public DynamicGenericSetADT() {
        this.random = new Random();
    }

    @Override
    public boolean exist(T value) {
        Node<T> aux = first;
        while (aux != null) {
            if (aux.value.equals(value)) return true;
            aux = aux.next;
        }
        return false;
    }

    @Override
    public void add(T value) {
        if (exist(value)) return;
        first = new Node<>(value, first);
        count++;
    }

    @Override
    public void remove(T value) {
        if (isEmpty()) return;
        if (first.value.equals(value)) {
            first = first.next;
            count--;
            return;
        }
        Node<T> prev = first;
        Node<T> current = first.next;
        while (current != null) {
            if (current.value.equals(value)) {
                prev.next = current.next;
                count--;
                return;
            }
            prev = current;
            current = current.next;
        }
    }

    @Override
    public T choose() {
        if (isEmpty()) throw new EmptyStructureException("El conjunto está vacío");
        int index = random.nextInt(count);
        Node<T> aux = first;
        for (int i = 0; i < index; i++) {
            aux = aux.next;
        }
        return aux.value;
    }

    @Override
    public boolean isEmpty() {
        return first == null;
    }
}
