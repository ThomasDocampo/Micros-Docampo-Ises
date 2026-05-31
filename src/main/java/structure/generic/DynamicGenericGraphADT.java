package structure.generic;

import exception.DuplicateElementException;
import exception.ElementNotFoundException;
import exception.EmptyStructureException;
import structure.genericNodes.GenericEdgeNode;
import structure.genericNodes.GenericVertexNode;

public class DynamicGenericGraphADT<T> implements GenericGraphADT<T> {

    private GenericVertexNode<T> firstVertex;

    private GenericVertexNode<T> findVertex(T value) {
        GenericVertexNode<T> current = this.firstVertex;
        while (current != null) {
            if (current.getValue().equals(value)) return current;
            current = current.getNext();
        }
        return null;
    }

    @Override
    public GenericSetADT<T> getVertexs() {
        GenericSetADT<T> set = new DynamicGenericSetADT<>();
        GenericVertexNode<T> current = this.firstVertex;
        while (current != null) {
            set.add(current.getValue());
            current = current.getNext();
        }
        return set;
    }

    @Override
    public void addVertex(T vertex) {
        if (this.firstVertex == null) {
            this.firstVertex = new GenericVertexNode<>(vertex, null, null);
            return;
        }

        GenericVertexNode<T> current = this.firstVertex;
        while (current.getNext() != null) {
            if (current.getValue().equals(vertex)) {
                throw new DuplicateElementException("El vértice ya existe");
            }
            current = current.getNext();
        }

        if (current.getValue().equals(vertex)) {
            throw new DuplicateElementException("El vértice ya existe");
        }

        current.setNext(new GenericVertexNode<>(vertex, null, null));
    }

    @Override
    public void removeVertex(T vertex) {
        if (this.isEmpty()) throw new EmptyStructureException("El grafo está vacío");

        GenericVertexNode<T> current = this.firstVertex;
        while (current != null) {
            GenericEdgeNode<T> edge = current.getEdgeNode();
            GenericEdgeNode<T> prev = null;
            while (edge != null) {
                if (edge.getTo().getValue().equals(vertex)) {
                    if (prev == null) current.setEdgeNode(edge.getNext());
                    else prev.setNext(edge.getNext());
                } else {
                    prev = edge;
                }
                edge = edge.getNext();
            }
            current = current.getNext();
        }

        if (this.firstVertex.getValue().equals(vertex)) {
            this.firstVertex = this.firstVertex.getNext();
            return;
        }

        GenericVertexNode<T> prevVertex = this.firstVertex;
        GenericVertexNode<T> currentVertex = this.firstVertex.getNext();
        while (currentVertex != null) {
            if (currentVertex.getValue().equals(vertex)) {
                prevVertex.setNext(currentVertex.getNext());
                return;
            }
            prevVertex = currentVertex;
            currentVertex = currentVertex.getNext();
        }

        throw new ElementNotFoundException("El vértice no existe");
    }

    @Override
    public void addEdge(T from, T to) {
        GenericVertexNode<T> fromNode = findVertex(from);
        GenericVertexNode<T> toNode = findVertex(to);

        if (fromNode == null || toNode == null) {
            throw new ElementNotFoundException("Alguno de los vértices no existe");
        }

        GenericEdgeNode<T> edge = fromNode.getEdgeNode();
        if (edge == null) {
            fromNode.setEdgeNode(new GenericEdgeNode<>(toNode, null));
            return;
        }

        while (edge.getNext() != null) {
            if (edge.getTo().getValue().equals(to)) {
                throw new DuplicateElementException("La arista ya existe");
            }
            edge = edge.getNext();
        }

        if (edge.getTo().getValue().equals(to)) {
            throw new DuplicateElementException("La arista ya existe");
        }

        edge.setNext(new GenericEdgeNode<>(toNode, null));
    }

    @Override
    public void removeEdge(T from, T to) {
        GenericVertexNode<T> fromNode = findVertex(from);
        if (fromNode == null) throw new ElementNotFoundException("El vértice no existe: " + from);

        GenericEdgeNode<T> edge = fromNode.getEdgeNode();
        if (edge == null) throw new ElementNotFoundException("La arista no existe");

        if (edge.getTo().getValue().equals(to)) {
            fromNode.setEdgeNode(edge.getNext());
            return;
        }

        GenericEdgeNode<T> prev = edge;
        edge = edge.getNext();
        while (edge != null) {
            if (edge.getTo().getValue().equals(to)) {
                prev.setNext(edge.getNext());
                return;
            }
            prev = edge;
            edge = edge.getNext();
        }

        throw new ElementNotFoundException("La arista no existe");
    }

    @Override
    public boolean existsEdge(T from, T to) {
        GenericVertexNode<T> fromNode = findVertex(from);
        if (fromNode == null) return false;

        GenericEdgeNode<T> edge = fromNode.getEdgeNode();
        while (edge != null) {
            if (edge.getTo().getValue().equals(to)) return true;
            edge = edge.getNext();
        }
        return false;
    }

    @Override
    public boolean isEmpty() {
        return this.firstVertex == null;
    }
}
