package structure.genericNodes;

public class GenericDictionaryNode<K, V> {

    private K key;
    private V value;
    private GenericDictionaryNode<K, V> next;

    public GenericDictionaryNode(K key, V value, GenericDictionaryNode<K, V> next) {
        this.key = key;
        this.value = value;
        this.next = next;
    }

    public K getKey() {
        return key;
    }

    public void setKey(K key) {
        this.key = key;
    }

    public V getValue() {
        return value;
    }

    public void setValue(V value) {
        this.value = value;
    }

    public GenericDictionaryNode<K, V> getNext() {
        return next;
    }

    public void setNext(GenericDictionaryNode<K, V> next) {
        this.next = next;
    }
}
