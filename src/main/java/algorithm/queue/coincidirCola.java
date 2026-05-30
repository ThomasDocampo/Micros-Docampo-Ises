package algorithm.queue;

import structure.definition.QueueADT;
import structure.implementation.StaticQueueADT;
import util.QueueADTutil;

import static util.QueueADTutil.copy;

//Determinar si el final de la Cola C1 coincide o no con la Cola C2.
public class coincidirCola {
    public static void main(String[] args) {
        QueueADT C1 = new StaticQueueADT();
        C1.add(1);
        C1.add(2);
        C1.add(3);
        C1.add(4);
        C1.add(5);
        QueueADTutil.print(C1);
        QueueADT C2 = new StaticQueueADT();
        C2.add(3);
        C2.add(4);
        C2.add(5);
        System.out.println("¿coinciden? "+coincidirCola(C1,C2));
    }

    public static boolean coincidirCola(QueueADT cola1, QueueADT cola2) {
        QueueADT copiaCola1 = new StaticQueueADT();
        QueueADT copiaCola2 = new StaticQueueADT();

        copy(cola1,copiaCola1);
        copy(cola2,copiaCola2);

        int sizeCola2 = sizeCola(cola2);
        while (!copiaCola1.isEmpty() && sizeCola(cola1) > sizeCola2) {
            copiaCola1.remove();
        }
        while (!copiaCola1.isEmpty() && !copiaCola2.isEmpty()) {
            if (copiaCola1.getElement() != copiaCola2.getElement()) {
                return false;
            }
            copiaCola2.remove();
            copiaCola1.remove();
        }
        return copiaCola1.isEmpty() && copiaCola2.isEmpty();



    }
    private static int sizeCola(QueueADT cola){
        QueueADT aux = new StaticQueueADT();
        copy(cola,aux);
        int size = 0;

        while (!aux.isEmpty()) {
            size++;
            aux.remove();
        }
        return size;
    }
}

