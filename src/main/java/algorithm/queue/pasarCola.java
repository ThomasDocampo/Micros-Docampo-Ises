package algorithm.queue;

import structure.definition.QueueADT;
import structure.implementation.StaticQueueADT;
import util.QueueADTutil;

//Pasar una Cola a otra //
public class pasarCola {
    public static void main(String[] args) {
        QueueADT cola = new StaticQueueADT();
        cola.add(1);
        cola.add(2);
        cola.add(3);
        QueueADTutil.print(cola);
        System.out.println("");
        QueueADT cola2 = new StaticQueueADT();
        pasar(cola,cola2);
        QueueADTutil.print(cola2);

    }
    public static void pasar(QueueADT cola,QueueADT destino){

        while(!cola.isEmpty()){ //AL PASAR NO QUEDA INVERSA COMO PILA! PARA UNA COLA INVERSA USO RECURSIVIDAD
            destino.add(cola.getElement());
            cola.remove();
        }
    }
}
