package algorithm.binarytree;

import structure.implementation.DynamicBinaryTreeADT;
import structure.implementation.StaticBinaryTreeADT;
import structure.definition.BinaryTreeADT;

//Dado un elemento, determinar si está o no en un ABB.
public class contieneArbol {
    public static void main(String[] args) {
        BinaryTreeADT arbol = new StaticBinaryTreeADT();
        arbol.add(1);
        arbol.add(2);
        arbol.add(3);

        System.out.println("El 1 esta? " + contiene(arbol,1));
        System.out.println("El 2 esta? " + contiene(arbol,2));
        System.out.println("El 40 esta? " + contiene(arbol,40));
    }

    public static boolean contiene(BinaryTreeADT arbol, int valor) {
        if (arbol.isEmpty()) {
            return false;
        }

        int valorRaiz = arbol.getRoot();

        if (valorRaiz == valor) {
            return true;
        } else if (valor < valorRaiz) {
            return contiene(arbol.getLeft(), valor);
        } else {
            return contiene(arbol.getRight(), valor);
        }
    }

}
