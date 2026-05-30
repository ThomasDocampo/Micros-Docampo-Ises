package algorithm.queue;

import structure.definition.QueueADT;
import structure.implementation.StaticQueueADT;
import util.QueueADTutil;

import static algorithm.queue.pasarCola.pasar;
import static util.QueueADTutil.copy;

/* Repartir una Cola C en dos mitades M1 y M2 de elementos consecutivos,
respetando el orden. Asumir que la cantidad de elementos de C es par. */
public class mitadesCola {
    public static void main(String[] args) {
        QueueADT cola = new StaticQueueADT();
        cola.add(1);
        cola.add(2);
        cola.add(3);
        cola.add(4);
        cola.add(5);
        cola.add(6);
        QueueADT M1 = new StaticQueueADT();
        QueueADT M2 = new StaticQueueADT();

        mitades(cola,M1,M2);
        System.out.println("M1 es: ");
        QueueADTutil.print(M1);
        System.out.println("M2 es: ");
        QueueADTutil.print(M2);
    }
    public static void mitades(QueueADT cola,QueueADT mitad1, QueueADT mitad2) {
        QueueADT aux = new StaticQueueADT();

        copy(cola, aux);
        int total = contar(aux);
        int mitad = contar(aux)/2;

        while (mitad < total) {
            mitad1.add(aux.getElement());
            aux.remove();
            total --;
        }
        while (!aux.isEmpty()) {
            mitad2.add(aux.getElement());
            aux.remove();
        }
    }

    public static int contar(QueueADT c1) {
        QueueADT aux = new StaticQueueADT();
        copy(c1,aux); //paso a una cola auxiliar para trabajar
        int contador= 0;
        while (!aux.isEmpty()) {
            contador++;
            aux.remove();
        }
        return contador;
    }
}
