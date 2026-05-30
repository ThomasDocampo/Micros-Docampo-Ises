package algorithm.queue;

import structure.definition.QueueADT;
import structure.implementation.StaticQueueADT;
import algorithm.queue.invertirCola;

import static algorithm.queue.invertirCola.invertir;
import static util.QueueADTutil.copy;

//Determinar si una Cola es capicúa o no. Para ser capicúa debe cumplir que el primer
//elemento es igual al último, el segundo igual al penúltimo, etc.
public class capicuaCola {
    public static void main(String[] args) {
        QueueADT Cola = new StaticQueueADT();
        Cola.add(1);
        Cola.add(2);
        Cola.add(3);
        Cola.add(3);
        Cola.add(2);
        Cola.add(1);
        Cola.add(4);
        System.out.println("La cola es capicua? "+capicua(Cola));
    }
    //planeo copiar a una cola auxiliar y comparar el get element con su inverso
    public static boolean capicua(QueueADT queue) {
        QueueADT aux = new StaticQueueADT();
        QueueADT queueinvertida = new StaticQueueADT();
        boolean capicua = true;

        copy(queue,aux); //aca copio la cola original
        invertir(aux,queueinvertida); //aca invierto la copia
        copy(queue,aux); // aca copio de nuevo la original para comparar! ya que la anterior copia quedo vacia

        while (!queueinvertida.isEmpty()) {
            if (aux.getElement() != queueinvertida.getElement()) {
                capicua = false;
                break;
            }
            queueinvertida.remove();
            aux.remove();
        }
        return capicua;
    }
}
