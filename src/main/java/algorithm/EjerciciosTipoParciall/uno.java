package algorithm.EjerciciosTipoParciall;

import structure.definition.QueueADT;
import structure.definition.SetADT;
import structure.definition.StackADT;
import structure.implementation.StaticQueueADT;
import structure.implementation.StaticSetADT;
import structure.implementation.StaticStackADT;
import util.QueueADTutil;
import util.SetADTutil;
import util.StackADTutil;

import static util.QueueADTutil.copy;

//dada una cola eliminar los elementos duplicados manteniendo
// la primera vez q aparecen , pasarlo a una pila en orden invertido, imprimir
public class uno {
    public static void main(String[] args) {
        QueueADT cola = new StaticQueueADT();
        cola.add(1);
        cola.add(2);
        cola.add(3);
        cola.add(2);
        QueueADTutil.print(cola);
        System.out.println("");
        StackADT pila = new StaticStackADT();
        SetADT Set = new StaticSetADT();
        EliminarDuplicadosYMandarloAPila(cola,pila,Set);
        StackADTutil.print(pila);


    }
    public static void EliminarDuplicadosYMandarloAPila(QueueADT queue,StackADT stack,SetADT set) {
        QueueADT aux = new StaticQueueADT();

        copy(queue, aux);
        while (!aux.isEmpty()) {
            int valor = aux.getElement();
            if (!set.exist(aux.getElement())) {
                set.add(valor);
                stack.add(valor);
            } aux.remove();
        }
    }
}
