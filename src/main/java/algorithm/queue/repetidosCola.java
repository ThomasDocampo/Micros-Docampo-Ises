package algorithm.queue;

import structure.definition.QueueADT;
import structure.implementation.StaticQueueADT;
import util.QueueADTutil;

import static algorithm.queue.pasarCola.pasar;
import static util.QueueADTutil.copy;

public class repetidosCola {
    public static void main (String[] args) {
        QueueADT cola = new StaticQueueADT();

        cola.add(1);
        cola.add(2);
        cola.add(3);
        cola.add(3);
        QueueADTutil.print(cola);
        System.out.println("");
        repetidos(cola);
        QueueADTutil.print(cola);
    }

    public static void repetidos(QueueADT colaRepetidos) {
        QueueADT aux = new StaticQueueADT();
        QueueADT colaSinRepetidos = new StaticQueueADT();
        pasar(colaRepetidos,aux); //paso la cola a un auxiliar

        while (!aux.isEmpty()) {
            boolean encontrar = false;
            copy(colaRepetidos,colaSinRepetidos);
            while (!colaSinRepetidos.isEmpty()) {
                if (colaSinRepetidos.getElement() == aux.getElement()) {
                    encontrar = true;
                    break;
                }
                colaSinRepetidos.remove();
            }
            if (!encontrar) {
                colaRepetidos.add(aux.getElement());
            }
            aux.remove();
        }
    }
}
