package algorithm.EjerciciosTipoParciall;

import structure.definition.StackADT;
import structure.implementation.StaticStackADT;
import util.StackADTutil;

import static algorithm.stack.copiarPila.Copiar;

//Borrar el elemento del medio de la pila A sin usar algo que no sea una pila.
public class cinco {
    public static void main (String[] args) {
        StackADT pilaA = new StaticStackADT();
        pilaA.add(1);
        pilaA.add(2);
        pilaA.add(3);
        pilaA.add(4);
        pilaA.add(5);

        BorrarMedio(pilaA);
        StackADTutil.print(pilaA);


    }
    public static void BorrarMedio(StackADT pilaA) {
        StackADT pilaAux = new StaticStackADT();

        Copiar(pilaA, pilaAux);
        int cantidad = ContarPila(pilaAux);
        int medio = cantidad / 2;

        StackADT temporal = new StaticStackADT();
        for (int i = 0; i < cantidad; i++) {
            int elem = pilaAux.getElement();
            pilaAux.remove();
            if (i != medio) {
                temporal.add(elem);
            }

        }
        while (!pilaA.isEmpty()) {
            pilaA.remove();
        }
        while (!temporal.isEmpty()) {
            pilaA.add(temporal.getElement());
            temporal.remove();
        }
    }

    public static int ContarPila(StackADT pilaA) {
        StackADT pilaAux = new StaticStackADT();

        Copiar(pilaA,pilaAux);
        int contador = 0;
        while (!pilaAux.isEmpty()) {
            contador++;
            pilaAux.remove();
        }
        return contador;
    }
}
