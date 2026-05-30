package algorithm.Adicional;


//Cree, inicialice y cargue la pila DADA, ordene los elementos.

import structure.definition.QueueADT;
import structure.definition.StackADT;
import structure.implementation.StaticQueueADT;
import structure.implementation.StaticStackADT;
import util.StackADTutil;

import static util.QueueADTutil.copy;

public class pila17 {
    public static void main(String[] args) {
        StackADT DADA = new StaticStackADT();
        DADA.add(1);
        DADA.add(5);
        DADA.add(7);
        DADA.add(2);
        DADA.add(4);
        ordenarElementos(DADA);
        StackADTutil.print(DADA);
    }

    public static void ordenarElementos(StackADT practica) {
        StackADT aux = new StaticStackADT();

        while (!practica.isEmpty()) {
            int tope = practica.getElement();
            practica.remove();


            while (!aux.isEmpty() && aux.getElement() > tope) {
                practica.add(aux.getElement());
                aux.remove();
            }
            aux.add(tope);
        }
        while (!aux.isEmpty()) {
            practica.add(aux.getElement());
            aux.remove();
        }
    }
}

