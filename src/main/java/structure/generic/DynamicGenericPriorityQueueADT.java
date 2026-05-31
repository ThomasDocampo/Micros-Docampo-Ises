package structure.generic;

import exception.EmptyStructureException;
import structure.genericNodes.GenericPriorityNode;

public class DynamicGenericPriorityQueueADT<T> implements GenericPriorityQueueADT<T> {

    private GenericPriorityNode<T> first;

    @Override
    public T getElement() {
        if (this.isEmpty()) throw new EmptyStructureException("No se puede obtener el valor de una cola vacía");
        return this.first.getValue();
    }

    @Override
    public int getPriority() {
        if (this.isEmpty()) throw new EmptyStructureException("No se puede obtener la prioridad de una cola vacía");
        return this.first.getPriority();
    }

    @Override
    public void add(T value, int priority) {
        if (this.isEmpty()) {
            this.first = new GenericPriorityNode<>(value, priority, null);
            return;
        }

        if (priority < this.first.getPriority()) {
            this.first = new GenericPriorityNode<>(value, priority, this.first);
            return;
        }

        GenericPriorityNode<T> current = this.first;
        while (current.getNext() != null && current.getNext().getPriority() <= priority) {
            current = current.getNext();
        }
        current.setNext(new GenericPriorityNode<>(value, priority, current.getNext()));
    }

    @Override
    public void remove() {
        if (this.isEmpty()) throw new EmptyStructureException("No se puede desacolar una cola vacía");
        this.first = this.first.getNext();
    }

    @Override
    public boolean isEmpty() {
        return this.first == null;
    }
}
