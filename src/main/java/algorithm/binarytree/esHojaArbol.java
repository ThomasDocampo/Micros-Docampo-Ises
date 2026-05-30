package algorithm.binarytree;

import structure.definition.BinaryTreeADT;
import structure.implementation.StaticBinaryTreeADT;

//Dado un elemento, determinar si es una hoja(ultimo elemento no tiene mas hijos) de un ABB.
public class esHojaArbol {
    public static void main(String[] args) {
        BinaryTreeADT arbol = new StaticBinaryTreeADT();
        arbol.add(1);
        arbol.add(2);
        arbol.add(3);
        arbol.add(4);

        System.out.println("¿Es hoja el 4? " + esHOJA(arbol, 4));
        System.out.println("¿Es hoja el 2? " + esHOJA(arbol, 2));
        System.out.println("¿Es hoja el 7? " + esHOJA(arbol, 7));
    }

    public static boolean esHOJA(BinaryTreeADT arbol, int posicion) {
        if (arbol.isEmpty()) {
            return false;
        }
        return esHojaRecursivo(arbol,posicion);
    }

    public static boolean esHojaRecursivo(BinaryTreeADT arbol, int posicion) {
        if (arbol.isEmpty()){
            return false;
        }

        if (arbol.getRoot() == posicion ) {
            return arbol.getLeft().isEmpty() && arbol.getRight().isEmpty();
        }

        if (posicion < arbol.getRoot()) {
            return esHojaRecursivo(arbol.getLeft(), posicion);
        } else
            return esHojaRecursivo(arbol.getRight(), posicion);
    }
}
