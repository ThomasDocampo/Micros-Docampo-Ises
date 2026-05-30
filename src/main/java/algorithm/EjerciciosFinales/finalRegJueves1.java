package algorithm.EjerciciosFinales;


import structure.definition.*;
import structure.implementation.*;
import util.SetADTutil;

import static util.BinaryTreeADTutil.printAll;

//dado una stack y un grafo devolver un árbol con los elementos en común. E imprimir árboles por nivel.
public class finalRegJueves1 {
    public static void main(String[] args) {
        StackADT pila = new StaticStackADT();
        pila.add(1);
        pila.add(2);
        pila.add(3);

        GraphADT grafo = new DynamicGraphADT();
        grafo.addVertx(1);
        grafo.addVertx(2);
        grafo.addEdge(1,2,1);

        BinaryTreeADT arbol = new StaticBinaryTreeADT();
        arbol = elementosComun(pila,grafo);
        printAll(arbol);
    }
    public static BinaryTreeADT elementosComun(StackADT pila, GraphADT grafo) {
        BinaryTreeADT arbol = new StaticBinaryTreeADT();

        if (pila.isEmpty() || grafo.isEmpty()) {
            return arbol;
        }

        // Hacer una copia de los vértices para no vaciar el grafo original
        SetADT verticesOriginal = grafo.getVertxs();

        while (!pila.isEmpty()) {
            int elemPila = pila.getElement();
            pila.remove();

            SetADT copiaVertices = new StaticSetADT();
            SetADTutil.copy(verticesOriginal, copiaVertices);

            while (!copiaVertices.isEmpty()) {
                int vertice = copiaVertices.choose();
                copiaVertices.remove(vertice);

                if (elemPila == vertice) {
                    arbol.add(vertice);
                }
            }
        }
        return arbol;
    }
}
