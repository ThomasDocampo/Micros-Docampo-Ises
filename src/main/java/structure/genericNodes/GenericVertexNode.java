package structure.genericNodes;

public class GenericVertexNode<T> {

    private T value;
    private GenericEdgeNode<T> edgeNode;
    private GenericVertexNode<T> next;

    public GenericVertexNode(T value, GenericEdgeNode<T> edgeNode, GenericVertexNode<T> next) {
        this.value = value;
        this.edgeNode = edgeNode;
        this.next = next;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public GenericEdgeNode<T> getEdgeNode() {
        return edgeNode;
    }

    public void setEdgeNode(GenericEdgeNode<T> edgeNode) {
        this.edgeNode = edgeNode;
    }

    public GenericVertexNode<T> getNext() {
        return next;
    }

    public void setNext(GenericVertexNode<T> next) {
        this.next = next;
    }
}
