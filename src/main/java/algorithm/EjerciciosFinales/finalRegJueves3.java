package algorithm.EjerciciosFinales;

import structure.definition.BinaryTreeADT;
import structure.definition.GraphADT;
import structure.definition.SetADT;
import structure.definition.SimpleDictionaryADT;
import structure.implementation.*;

// dado un árbol y diccionario simple devolver un grafo con los elementos en común.
public class finalRegJueves3 {
    public static void main(String[] args) {
        BinaryTreeADT arbol = new DynamicBinaryTreeADT();
        arbol.add(1);
        arbol.add(2);
        arbol.add(3);

        SimpleDictionaryADT dic = new StaticSimpleDictionaryADT();
        dic.add(1, 2);
        dic.add(4, 5);

        GraphADT grafoComun = elementosEnComun(arbol, dic);

        // Imprimir vértices en común
        SetADT vertices = grafoComun.getVertxs();
        while (!vertices.isEmpty()) {
            int v = vertices.choose();
            System.out.println("Vertice en común: " + v);
            vertices.remove(v);
        }
    }

    public static GraphADT elementosEnComun(BinaryTreeADT arbol, SimpleDictionaryADT dic) {
        GraphADT grafo = new DynamicGraphADT(); // Usa tu implementación de grafo
        if (!arbol.isEmpty()) {
            recorrerYAgregar(arbol, dic.getKeys(), grafo);
        }
        return grafo;
    }

    private static void recorrerYAgregar(BinaryTreeADT nodo, SetADT claves, GraphADT grafo) {
        if (nodo == null || nodo.isEmpty()) {
            return;
        }

        // Recorrido in-order
        recorrerYAgregar(nodo.getLeft(), claves, grafo);

        if (claves.exist(nodo.getRoot())) {
            grafo.addVertx(nodo.getRoot());
        }

        recorrerYAgregar(nodo.getRight(), claves, grafo);
    }
}