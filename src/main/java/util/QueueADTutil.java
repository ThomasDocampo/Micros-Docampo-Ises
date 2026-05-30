package util;

import structure.definition.QueueADT;
import structure.implementation.StaticQueueADT;

import static algorithm.queue.pasarCola.pasar;

public class QueueADTutil {
    public static void copy(QueueADT original,QueueADT copia) {
        QueueADT aux = new StaticQueueADT();
        pasar(original,aux);

        while (!aux.isEmpty()) {
            original.add(aux.getElement());
            copia.add(aux.getElement());
            aux.remove();
        }
    }

    public static void print(QueueADT original) {
        QueueADT aux = new StaticQueueADT();
        copy(original,aux);
        while (!aux.isEmpty()) {
            System.out.println(aux.getElement());
            aux.remove();

        }
    }
}
