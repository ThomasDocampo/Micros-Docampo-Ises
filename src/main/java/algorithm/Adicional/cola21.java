package algorithm.Adicional;

import structure.definition.QueueADT;
import structure.definition.StackADT;
import structure.implementation.StaticQueueADT;
import util.QueueADTutil;

import static algorithm.queue.invertirCola.invertir;
import static algorithm.queue.pasarCola.pasar;
import static util.QueueADTutil.copy;

//Cree e inicialice la cola DADA. Pase el primer elemento de la cola DADA a su última
//posición, dejando los restantes elementos en el orden original.
public class cola21 {
    public static void main(String[] args) {
        QueueADT DADA = new StaticQueueADT();
        QueueADT resultado = new StaticQueueADT();
        DADA.add(1);
        DADA.add(2);
        DADA.add(3);
        DADA.add(4);
        QueueADTutil.print(DADA);
        System.out.println("");

        pasarUltElem(DADA);
        QueueADTutil.print(DADA);
    }
    public static void pasarUltElem(QueueADT Cola) {
        QueueADT aux = new StaticQueueADT();

        pasar(Cola, aux);
        int PrimerElemento = aux.getElement(); //consigo el ultimo elemento de aux(el primero de la Cola)
        aux.remove(); //elimino el ultimo de la aux, osea el primero de la cola
        copy(aux,Cola);
        Cola.add(PrimerElemento);

    }
}
