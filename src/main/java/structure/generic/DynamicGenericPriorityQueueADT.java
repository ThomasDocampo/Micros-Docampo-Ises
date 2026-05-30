package structure.generic;

import exception.EmptyStructureException;

public class DynamicGenericPriorityQueueADT<T> implements GenericPriorityQueueADT<T> {

    private static class Node<T> {
        T value;
        int priority;
        Node<T> next;
        Node(T value, int priority, Node<T> next) {
            this.value = value;
            this.priority = priority;
            this.next = next;
        }
    }

    private Node<T> first;

    @Override
    public T getElement() {
        if (isEmpty()) throw new EmptyStructureException("Cola con prioridad vacía");
        return first.value;
    }

    @Override
    public int getPriority() {
        if (isEmpty()) throw new EmptyStructureException("Cola con prioridad vacía");
        return first.priority;
    }

    @Override
    public void add(T value, int priority) {
        if (isEmpty() || priority < first.priority) {
            first = new Node<>(value, priority, first);
            return;
        }
        Node<T> current = first;
        while (current.next != null && current.next.priority <= priority) {
            current = current.next;
        }
        current.next = new Node<>(value, priority, current.next);
    }

    @Override
    public void remove() {
        if (isEmpty()) throw new EmptyStructureException("Cola con prioridad vacía");
        first = first.next;
    }

    @Override
    public boolean isEmpty() {
        return first == null;
    }
}
