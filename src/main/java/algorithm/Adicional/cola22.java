package algorithm.Adicional;


import structure.definition.QueueADT;
import structure.definition.SetADT;
import structure.implementation.StaticQueueADT;
import util.QueueADTutil;

import static util.QueueADTutil.copy;

// Dado dos colas, escribi un programa que las intercale. Por ejemplo, si tenes la cola
//A = [1, 3, 5] y la cola B = [2, 4, 6], el resultado debería ser una nueva cola C = [1, 2,
//3, 4, 5, 6].
public class cola22 {
    public static void main(String[] args) {
        QueueADT cola1 = new StaticQueueADT();
        QueueADT cola2 = new StaticQueueADT();

        cola1.add(1);
        cola1.add(3);
        cola1.add(5);

        cola2.add(2);
        cola2.add(4);
        cola2.add(6);
        QueueADT resultado = new StaticQueueADT();

        intercambiarColas(cola1,cola2,resultado);
        QueueADTutil.print(resultado);

    }

    public static QueueADT intercambiarColas(QueueADT c1, QueueADT c2, QueueADT resultado) {
        QueueADT auxC1 = new StaticQueueADT();
        copy(c1, auxC1);

        QueueADT auxC2 = new StaticQueueADT();
        copy(c2, auxC2);

        //recorro las colas con || "or"  esto permite que ninguna quede vacia
        while (!auxC1.isEmpty() || !auxC2.isEmpty()) {
            if (!auxC1.isEmpty()) {
                resultado.add(auxC1.getElement());
                auxC1.remove();
            } if (!auxC2.isEmpty()) {
                resultado.add(auxC2.getElement());
                auxC2.remove();
            }
        } return resultado;
    }
}
