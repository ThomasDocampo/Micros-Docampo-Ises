package algorithm.EjerciciosTipoParciall;

import structure.definition.QueueADT;
import structure.definition.SetADT;
import structure.implementation.StaticQueueADT;
import structure.implementation.StaticSetADT;
import util.QueueADTutil;
import util.SetADTutil;

import static util.QueueADTutil.copy;

//Unir dos colas sin duplicados, fusionen manteniendo orden eliminando duplicados
public class dos {
    public static void main(String[] args) {
        QueueADT cola1 = new StaticQueueADT();
        QueueADT cola2 = new StaticQueueADT();

        cola1.add(1);
        cola1.add(2);
        cola1.add(3);

        cola2.add(4);
        cola2.add(5);
        cola2.add(6);

        QueueADT colaResultado = new StaticQueueADT();
        SetADT resultado = FusionarColas(cola1, cola2, colaResultado);
        System.out.println("Cola Resultado:");
        QueueADTutil.print(colaResultado);

        System.out.println("Set con los valores sin duplicados:");
        SetADTutil.print(resultado);
    }

    public static SetADT FusionarColas(QueueADT queue1, QueueADT queue2, QueueADT colaConjunto) {
        QueueADT auxQueue1 = new StaticQueueADT();
        QueueADT auxQueue2 = new StaticQueueADT();
        SetADT resultadoSet = new StaticSetADT();

        copy(queue1, auxQueue1);
        copy(queue2, auxQueue2);

        while (!auxQueue1.isEmpty()) {
            int valor = auxQueue1.getElement();
            if (!resultadoSet.exist(valor)) {
                resultadoSet.add(valor);
                colaConjunto.add(valor);
            }
            auxQueue1.remove();
        }
        while (!auxQueue2.isEmpty()) {
            int valor = auxQueue2.getElement();
            if (!resultadoSet.exist(valor)) {
                resultadoSet.add(valor);
                colaConjunto.add(valor);
            }
                auxQueue2.remove();
        }
        return resultadoSet;
    }
}
