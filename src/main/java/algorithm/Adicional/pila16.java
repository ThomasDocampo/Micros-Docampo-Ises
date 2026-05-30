package algorithm.Adicional;

import structure.definition.StackADT;
import structure.implementation.StaticStackADT;
import util.StackADTutil;

import static algorithm.stack.copiarPila.Copiar;
import static algorithm.stack.pasarPila.pasar;
import static util.StackADTutil.copy;

//cree pila DADA elimine los repetidos de la misma dejando un ejemplar
public class pila16 {
    public static void main (String[] args) {
        StackADT DADA = new StaticStackADT();
        DADA.add(1);
        DADA.add(2);
        DADA.add(3);
        DADA.add(4);
        DADA.add(4);
        DADA.add(3);
        eliminarRepetidos(DADA);
        StackADTutil.print(DADA);
    }

    public static void eliminarRepetidos(StackADT pilaConRepetidos) {
        StackADT aux = new StaticStackADT();
        StackADT pilaDeRepetidos = new StaticStackADT();

        pasar(pilaConRepetidos,aux); //paso la pila 1 a auxiliar
        while (!aux.isEmpty()) {
            boolean encontrar = false;
            Copiar(pilaConRepetidos,pilaDeRepetidos);
            while (!pilaDeRepetidos.isEmpty()) {
                if (aux.getElement() == pilaDeRepetidos.getElement()) {
                    encontrar = true;
                    break;
                } pilaDeRepetidos.remove();

            } if (!encontrar) {
                pilaConRepetidos.add(aux.getElement());
            }
            aux.remove();

        }
    }
}
