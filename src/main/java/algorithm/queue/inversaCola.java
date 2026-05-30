package algorithm.queue;


import structure.definition.QueueADT;
import structure.implementation.StaticQueueADT;

import static algorithm.queue.invertirCola.invertir;
import static util.QueueADTutil.copy;

//Determinar si la Cola C1 es la inversa de la Cola C2. Dos Colas serán inversas, si tienen
//los mismos elementos pero en orden inverso.
public class inversaCola {
    public static void main (String[] args) {
        QueueADT C1 = new StaticQueueADT();
        C1.add(1);
        C1.add(2);
        C1.add(3);

        QueueADT C2 = new StaticQueueADT();
        C2.add(3);
        C2.add(2);
        C2.add(1);

        System.out.println("Las colas son inversas?"+colasInversas(C1,C2));

    }
    public static boolean colasInversas(QueueADT cola1, QueueADT cola2) {
        QueueADT aux = new StaticQueueADT();
        QueueADT aux2 = new StaticQueueADT();
        copy(cola1,aux);

        invertir(cola2,aux2);

        boolean inversa = true;
        while (!aux.isEmpty() && !aux2.isEmpty()) {
            if (aux.isEmpty() || aux2.isEmpty()) {
                inversa = false;
                break;
            } else if (aux.getElement() != aux2.getElement()) {
                inversa = false;
                break;
            }
            aux.remove();
            aux2.remove();
            }
        return inversa;
        }

    }

