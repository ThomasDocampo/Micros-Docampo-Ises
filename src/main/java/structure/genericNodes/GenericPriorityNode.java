package structure.genericNodes;

public class GenericPriorityNode<T> {

    private T value;
    private int priority;
    private GenericPriorityNode<T> next;

    public GenericPriorityNode(T value, int priority, GenericPriorityNode<T> next) {
        this.value = value;
        this.priority = priority;
        this.next = next;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public GenericPriorityNode<T> getNext() {
        return next;
    }

    public void setNext(GenericPriorityNode<T> next) {
        this.next = next;
    }
}
