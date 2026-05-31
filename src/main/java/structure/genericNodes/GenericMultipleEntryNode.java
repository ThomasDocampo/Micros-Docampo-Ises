package structure.genericNodes;

public class GenericMultipleEntryNode<K, V> {

    private K key;
    private GenericNode<V> firstValue;
    private int count;
    private GenericMultipleEntryNode<K, V> next;

    public GenericMultipleEntryNode(K key, GenericNode<V> firstValue, int count, GenericMultipleEntryNode<K, V> next) {
        this.key = key;
        this.firstValue = firstValue;
        this.count = count;
        this.next = next;
    }

    public K getKey() {
        return key;
    }

    public void setKey(K key) {
        this.key = key;
    }

    public GenericNode<V> getFirstValue() {
        return firstValue;
    }

    public void setFirstValue(GenericNode<V> firstValue) {
        this.firstValue = firstValue;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public GenericMultipleEntryNode<K, V> getNext() {
        return next;
    }

    public void setNext(GenericMultipleEntryNode<K, V> next) {
        this.next = next;
    }
}
