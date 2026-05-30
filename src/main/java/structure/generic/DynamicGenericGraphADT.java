package structure.generic;

import exception.EmptyStructureException;

public class DynamicGenericGraphADT<T> implements GenericGraphADT<T> {

    private static class EdgeNode<T> {
        T to;
        int weight;
        EdgeNode<T> next;
        EdgeNode(T to, int weight, EdgeNode<T> next) {
            this.to = to;
            this.weight = weight;
            this.next = next;
        }
    }

    private static class VertexNode<T> {
        T vertex;
        EdgeNode<T> edges;
        VertexNode<T> next;
        VertexNode(T vertex) {
            this.vertex = vertex;
        }
    }

    private VertexNode<T> first;

    private VertexNode<T> findVertex(T vertex) {
        VertexNode<T> aux = first;
        while (aux != null) {
            if (aux.vertex.equals(vertex)) return aux;
            aux = aux.next;
        }
        return null;
    }

    @Override
    public GenericSetADT<T> getVertexs() {
        GenericSetADT<T> set = new DynamicGenericSetADT<>();
        VertexNode<T> aux = first;
        while (aux != null) {
            set.add(aux.vertex);
            aux = aux.next;
        }
        return set;
    }

    @Override
    public void addVertex(T vertex) {
        if (findVertex(vertex) != null) return;
        VertexNode<T> newNode = new VertexNode<>(vertex);
        newNode.next = first;
        first = newNode;
    }

    @Override
    public void removeVertex(T vertex) {
        if (isEmpty()) return;
        if (first.vertex.equals(vertex)) {
            first = first.next;
            return;
        }
        VertexNode<T> prev = first;
        VertexNode<T> current = first.next;
        while (current != null) {
            if (current.vertex.equals(vertex)) {
                prev.next = current.next;
                return;
            }
            prev = current;
            current = current.next;
        }
    }

    @Override
    public void addEdge(T from, T to, int weight) {
        VertexNode<T> fromNode = findVertex(from);
        if (fromNode == null) return;
        fromNode.edges = new EdgeNode<>(to, weight, fromNode.edges);
    }

    @Override
    public void removeEdge(T from, T to) {
        VertexNode<T> fromNode = findVertex(from);
        if (fromNode == null || fromNode.edges == null) return;
        if (fromNode.edges.to.equals(to)) {
            fromNode.edges = fromNode.edges.next;
            return;
        }
        EdgeNode<T> prev = fromNode.edges;
        EdgeNode<T> current = fromNode.edges.next;
        while (current != null) {
            if (current.to.equals(to)) {
                prev.next = current.next;
                return;
            }
            prev = current;
            current = current.next;
        }
    }

    @Override
    public boolean existsEdge(T from, T to) {
        VertexNode<T> fromNode = findVertex(from);
        if (fromNode == null) return false;
        EdgeNode<T> aux = fromNode.edges;
        while (aux != null) {
            if (aux.to.equals(to)) return true;
            aux = aux.next;
        }
        return false;
    }

    @Override
    public int edgeWeight(T from, T to) {
        VertexNode<T> fromNode = findVertex(from);
        if (fromNode == null) throw new EmptyStructureException("Vértice no encontrado");
        EdgeNode<T> aux = fromNode.edges;
        while (aux != null) {
            if (aux.to.equals(to)) return aux.weight;
            aux = aux.next;
        }
        throw new EmptyStructureException("Arista no encontrada");
    }

    @Override
    public boolean isEmpty() {
        return first == null;
    }
}
