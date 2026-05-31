package structure.genericNodes;

public class GenericEdgeNode<T> {

    private GenericVertexNode<T> to;
    private GenericEdgeNode<T> next;

    public GenericEdgeNode(GenericVertexNode<T> to, GenericEdgeNode<T> next) {
        this.to = to;
        this.next = next;
    }

    public GenericVertexNode<T> getTo() {
        return to;
    }

    public void setTo(GenericVertexNode<T> to) {
        this.to = to;
    }

    public GenericEdgeNode<T> getNext() {
        return next;
    }

    public void setNext(GenericEdgeNode<T> next) {
        this.next = next;
    }
}
