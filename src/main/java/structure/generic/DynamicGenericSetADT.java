package structure.generic;

import exception.EmptyStructureException;
import structure.genericNodes.GenericNode;
import java.util.Random;

public class DynamicGenericSetADT<T> implements GenericSetADT<T> {

    private GenericNode<T> first;
    private int count;
    private final Random random;

    public DynamicGenericSetADT() {
        this.random = new Random();
    }

    @Override
    public boolean exist(T value) {
        GenericNode<T> aux = this.first;
        while (aux != null) {
            if (aux.getValue().equals(value)) return true;
            aux = aux.getNext();
        }
        return false;
    }

    @Override
    public void add(T value) {
        if (this.exist(value)) return;
        this.first = new GenericNode<>(value, this.first);
        this.count++;
    }

    @Override
    public void remove(T value) {
        if (this.first == null) return;

        if (this.first.getValue().equals(value)) {
            this.first = this.first.getNext();
            this.count--;
            return;
        }

        GenericNode<T> prev = this.first;
        GenericNode<T> current = this.first.getNext();
        while (current != null) {
            if (current.getValue().equals(value)) {
                prev.setNext(current.getNext());
                this.count--;
                return;
            }
            prev = current;
            current = current.getNext();
        }
    }

    @Override
    public T choose() {
        if (this.isEmpty()) throw new EmptyStructureException("No se puede elegir un elemento de un conjunto vacío");
        int index = this.random.nextInt(this.count);
        GenericNode<T> aux = this.first;
        for (int i = 0; i < index; i++) {
            aux = aux.getNext();
        }
        return aux.getValue();
    }

    @Override
    public boolean isEmpty() {
        return this.first == null;
    }
}
