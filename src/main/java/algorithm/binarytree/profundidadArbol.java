package algorithm.binarytree;


import com.sun.source.tree.BinaryTree;
import structure.definition.BinaryTreeADT;
import structure.implementation.StaticBinaryTreeADT;

//Dado un elemento, calcular su profundidad(longitud del camino x a la raiz) en el ABB.
public class profundidadArbol {
    public static void main(String[] args) {
        BinaryTreeADT arbol = new StaticBinaryTreeADT();
        arbol.add(1);
        arbol.add(2);
        arbol.add(3);
    }
}
   /* public static int profundidad(BinaryTreeADT arbol, int elemento, int profundidad) {
        if (arbol.isEmpty()) {
            return 1;
        }
        if (arbol.getRoot() == elemento) {
            return profundidad;
        }
        if (elemento < arbol.getRoot()) {

        }
    }


}*/
