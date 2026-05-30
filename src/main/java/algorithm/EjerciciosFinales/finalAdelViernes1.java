package algorithm.EjerciciosFinales;


import structure.definition.BinaryTreeADT;
import structure.definition.GraphADT;
import structure.definition.QueueADT;
import structure.definition.SetADT;
import structure.implementation.DynamicGraphADT;
import structure.implementation.StaticBinaryTreeADT;
import structure.implementation.StaticQueueADT;

import static util.QueueADTutil.print;

//1) dar una cola de elementos en comun entre un grafo y un árbol.
public class finalAdelViernes1 {
    public static void main(String[] args) {
        QueueADT cola = new StaticQueueADT();

        GraphADT grafo = new DynamicGraphADT();
        grafo.addVertx(1);
        grafo.addVertx(2);
        grafo.addEdge(1,2,1);

        BinaryTreeADT arbol = new StaticBinaryTreeADT();
        arbol.add(1);
        arbol.add(2);
        arbol.add(3);

        cola = elementosComun(grafo,arbol);
        print(cola);
    }
    public static QueueADT elementosComun(GraphADT grafo, BinaryTreeADT arbol) {
        QueueADT cola = new StaticQueueADT();
        if (grafo.isEmpty() || arbol.isEmpty()) {
            return cola; // si alguno está vacío, no hay elementos en común
        }

        // Copiamos los vértices del grafo
        SetADT vertices = grafo.getVertxs();

        while (!vertices.isEmpty()) {
            int vertice = vertices.choose();
            vertices.remove(vertice);

            // Si el vértice también está en el árbol, lo agregamos a la cola
            if (estaEnArbol(arbol, vertice)) {
                cola.add(vertice);
            }
        }

        return cola;
    }
    private static boolean estaEnArbol(BinaryTreeADT arbol, int valor) {
        if (arbol == null || arbol.isEmpty()) {
            return false;
        }

        if (arbol.getRoot() == valor) {
            return true;
        }

        return estaEnArbol(arbol.getLeft(), valor) || estaEnArbol(arbol.getRight(), valor);
    }


}
