package algorithm.EjerciciosTipoParciall;

import structure.definition.QueueADT;
import structure.definition.SetADT;
import structure.definition.StackADT;
import structure.implementation.StaticQueueADT;
import structure.implementation.StaticSetADT;
import structure.implementation.StaticStackADT;
import util.SetADTutil;

import static algorithm.stack.copiarPila.Copiar;
import static util.QueueADTutil.copy;

//Dada una cola y una pila determinar cuales están en común usando un set
public class cuatro {
    public static void main (String[] args) {
        SetADT set = new StaticSetADT();
        StackADT pila = new StaticStackADT();
        QueueADT cola = new StaticQueueADT();

        pila.add(1);
        pila.add(2);
        pila.add(3);

        cola.add(1);
        cola.add(2);

        ElementosEnComun(pila,cola,set);
        SetADTutil.print(set);
    }

    public static void ElementosEnComun(StackADT pila, QueueADT cola,SetADT set) {
        StackADT auxPila = new StaticStackADT();
        QueueADT auxCola = new StaticQueueADT();

        Copiar(pila,auxPila); //copio la pila a una auxiliar

        copy(cola,auxCola);//copio la cola a un auxiliar

        SetADT auxSet = new StaticSetADT();
        while (!auxPila.isEmpty()) {
            int elementoPila = auxPila.getElement();
            auxSet.add(elementoPila);
            auxPila.remove();
        }
        while (!auxCola.isEmpty()) {
            int elementoCola = auxCola.getElement();
            if (auxSet.exist(elementoCola)) {
                set.add(elementoCola);
            }
            auxCola.remove();
        }


    }
}
