package algorithm.stack;

import structure.definition.SetADT;
import structure.definition.StackADT;
import structure.implementation.StaticSetADT;
import structure.implementation.StaticStackADT;
import util.SetADTutil;
import util.StackADTutil;

import static algorithm.stack.copiarPila.Copiar;
import static algorithm.stack.pasarPila.pasar;
import static util.StackADTutil.copy;

//Generar el conjunto de elementos que se repiten en una Pila.
public class conjuntoRepetidosPila {
    public static void main (String[] args) {
        StackADT pila = new StaticStackADT();
        SetADT conjunto1 = new StaticSetADT();
        pila.add(1);
        pila.add(2);
        pila.add(3);
        pila.add(4);
        pila.add(4);
        pila.add(3);
        pila.add(5);
        repetidosSet(pila, conjunto1);
        StackADTutil.print(pila);

        System.out.println("Los elementos que se repiten son: ");
        SetADTutil.print(conjunto1);
    }

    public static void repetidosSet(StackADT pilaConRepetidos, SetADT conjunto1) {
        StackADT aux = new StaticStackADT();
        Copiar(pilaConRepetidos,aux); //copiamos a una aux

        SetADT elementos = new StaticSetADT();

        while (!aux.isEmpty()) {
            int elem = aux.getElement();
            aux.remove();

            if (!elementos.exist(elem)) {
                elementos.add(elem);
            } else {
                conjunto1.add(elem);
            }
        }

    }
}
