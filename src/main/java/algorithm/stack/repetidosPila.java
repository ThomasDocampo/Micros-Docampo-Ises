package algorithm.stack;

import structure.definition.StackADT;
import structure.implementation.StaticStackADT;
import util.StackADTutil;

import static algorithm.stack.copiarPila.Copiar;
import static algorithm.stack.pasarPila.pasar;
//Generar el conjunto de elementos que se repiten en una Pila.
public class repetidosPila {
    public static void main(String[] args) {
        StackADT stack = new StaticStackADT();
        stack.add(1);
        stack.add(2);
        stack.add(3);
        stack.add(4);
        stack.add(4);
        stack.add(4);
        repetidos(stack);
        StackADTutil.print(stack);
    }

    public static void repetidos(StackADT pilaConRepetidos) {
        StackADT aux = new StaticStackADT();
        StackADT pilaDeRepetidos = new StaticStackADT();

        pasar(pilaConRepetidos,aux);
        while (!aux.isEmpty()) {
            boolean encontrar = false;
            Copiar(pilaConRepetidos,pilaDeRepetidos);
            while(!pilaDeRepetidos.isEmpty()) {
                if (aux.getElement() == pilaDeRepetidos.getElement()) {
                    encontrar = true;
                    break;
                }pilaDeRepetidos.remove();
            }
            if (!encontrar) {
                pilaConRepetidos.add(aux.getElement());
            }
            aux.remove();
        }
    }
}
