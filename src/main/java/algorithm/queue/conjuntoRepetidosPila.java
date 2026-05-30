package algorithm.queue;

import structure.definition.QueueADT;
import structure.definition.SetADT;
import structure.implementation.StaticQueueADT;
import structure.implementation.StaticSetADT;
import util.QueueADTutil;
import util.SetADTutil;

import static algorithm.queue.pasarCola.pasar;
import static util.QueueADTutil.copy;


//Generar el conjunto de elementos que se repiten en una Cola, al menos mas de una vez.
public class conjuntoRepetidosPila {
    public static void main(String[] args) {
        QueueADT q = new StaticQueueADT();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(5);
        q.add(5);
        SetADT s = new StaticSetADT();

        RepetidosC(q,s);
        QueueADTutil.print(q);
        System.out.println("el conjunto de repetidos es:");
        SetADTutil.print(s);
    }
    public static void RepetidosC(QueueADT colaRepetidos, SetADT conjuntoRepetidos) {
        QueueADT aux = new StaticQueueADT();

        SetADT vistos = new StaticSetADT();

        copy(colaRepetidos,aux);

        while (!aux.isEmpty()) {
            int elemento = aux.getElement();
            aux.remove();

            if (!vistos.exist(elemento)) {
                vistos.add(elemento);
            } else {
                conjuntoRepetidos.add(elemento);
            }

        }
    }
}
