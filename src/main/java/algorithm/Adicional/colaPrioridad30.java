package algorithm.Adicional;

import structure.definition.PriorityQueueADT;
import structure.implementation.StaticPriorityQueueADT;
import util.PriorityQueueADTutil;

//Eliminar de una cola con prioridad un elemento con una prioridad especifica.
public class colaPrioridad30 {
    public static void main(String[] args) {
        PriorityQueueADT cola = new StaticPriorityQueueADT();
        cola.add(1,2);
        cola.add(3,4);
        cola.add(5,6);

        PriorityQueueADTutil.print(cola);
        System.out.println("La cola de prioridad con la prioridad eliminada  es: ");
        EliminarColaPrioridad(cola,2);
        PriorityQueueADTutil.print(cola);

    }
    public static void EliminarColaPrioridad(PriorityQueueADT cola, int targetPriority) {

        int elemento = cola.getElement();
        int priority = cola.getPriority();
        cola.remove();

        if (cola.getPriority() == targetPriority) {
            EliminarColaPrioridad(cola, targetPriority);
            cola.add(elemento,priority);
        }
        }

}

