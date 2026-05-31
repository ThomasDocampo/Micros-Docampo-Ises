package structure.generic;

public interface GenericGraphADT<T> {
    GenericSetADT<T> getVertexs();
    void addVertex(T vertex);
    void removeVertex(T vertex);
    void addEdge(T from, T to);
    void removeEdge(T from, T to);
    boolean existsEdge(T from, T to);
    boolean isEmpty();
}
