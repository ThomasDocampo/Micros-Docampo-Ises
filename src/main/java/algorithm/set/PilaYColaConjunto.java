package algorithm.set;

import structure.definition.QueueADT;
import structure.definition.SetADT;
import structure.definition.StackADT;
import structure.implementation.StaticQueueADT;
import structure.implementation.StaticSetADT;
import structure.implementation.StaticStackADT;
import util.SetADTutil;

import static algorithm.stack.copiarPila.Copiar;
import static util.QueueADTutil.copy;


// Generar el conjunto de elementos que están tanto en la Pila P y en la Cola C.
public class PilaYColaConjunto {
    public static void main (String[] args) {
        SetADT set1 = new StaticSetADT();
        StackADT P = new StaticStackADT();
        QueueADT C = new StaticQueueADT();

        P.add(1);
        P.add(2);
        P.add(3);

        C.add(4);
        C.add(5);
        C.add(6);
        SetADT resultado = GenerarConjunto(P,C,set1);
        SetADTutil.print(resultado);
    }

    public static SetADT GenerarConjunto(StackADT pila, QueueADT cola, SetADT set) {
        StackADT auxP = new StaticStackADT();
        QueueADT auxC = new StaticQueueADT();

        Copiar(pila,auxP);// primero copio la pila a una auxiliar
        copy(cola,auxC);


        while (!auxP.isEmpty()) {
            int elemento = auxP.getElement();
            if (!set.exist(elemento)){
                set.add(elemento);
            } auxP.remove();

        }
        while (!auxC.isEmpty()) {
            int elemento1 = auxC.getElement();
            if (!set.exist(elemento1)) {
                set.add(elemento1);
            } auxC.remove();
        }
        return set;

    }


}
