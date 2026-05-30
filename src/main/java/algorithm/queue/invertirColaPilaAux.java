package algorithm.queue;

import structure.definition.QueueADT;
import structure.definition.StackADT;
import structure.implementation.StaticQueueADT;
import structure.implementation.StaticStackADT;
import util.QueueADTutil;
import util.StackADTutil;

//invertir una cola con una pila(stack) auxiliar!
public class invertirColaPilaAux {
    public static void main(String[] args) {
        QueueADT cola = new StaticQueueADT();
        cola.add(1);
        cola.add(2);
        cola.add(3);
        QueueADTutil.print(cola);
        System.out.println("");

        QueueADT colaInvertida = new StaticQueueADT();

        invertirColaAux(cola, colaInvertida);
        QueueADTutil.print(colaInvertida);

    }
    public static void invertirColaAux(QueueADT original, QueueADT pasada) {
        StackADT aux = new StaticStackADT();

        while (!original.isEmpty()) {
            aux.add(original.getElement());
            original.remove();
        }
        while (!aux.isEmpty()) {
            pasada.add(aux.getElement());
            aux.remove();
        }
    }
}
