package algorithm.set;

import structure.definition.QueueADT;
import structure.definition.SetADT;
import structure.definition.StackADT;
import structure.implementation.StaticQueueADT;
import structure.implementation.StaticSetADT;
import structure.implementation.StaticStackADT;

import static algorithm.set.igualesConjuntos.Iguales;
import static algorithm.stack.copiarPila.Copiar;
import static util.QueueADTutil.copy;

//Determinar si los elementos de una Pila P son los mismos que los de una Cola C.
// No interesa el orden ni si están repetidos o no.
public class pilaYColaIguales {
    public static void main(String[] args) {
        SetADT set = new StaticSetADT();
        SetADT set1 = new StaticSetADT();
        StackADT P = new StaticStackADT();
        QueueADT C = new StaticQueueADT();

        P.add(1);
        P.add(2);
        P.add(3);

        C.add(1);
        C.add(2);
        C.add(3);
        Boolean resultado = PyCIguales(P,C);
        System.out.println(resultado);
    }

    public static boolean PyCIguales(StackADT pila, QueueADT cola) {
        StackADT auxP = new StaticStackADT();
        QueueADT auxC = new StaticQueueADT();
        SetADT set1 = new StaticSetADT();
        SetADT set2 = new StaticSetADT();
        Copiar(pila,auxP);//lo hago asi para entender bien que copio la pila a una auxiliar!
        copy(cola,auxC);
        //n
        while (!auxP.isEmpty()) { //recorro la pila auxiliar
            int elementoPila = auxP.getElement(); //agarro el tope
            if (!set1.exist(elementoPila)) { //si no existe en el conjunto el tope de la aux,
                set1.add(elementoPila); // añado el tope al conjunto1
            } auxP.remove(); //lo elimino de la auxP
        } //n
        while (!auxC.isEmpty()) {
            int elementoC = auxC.getElement();
            if (!set2.exist(elementoC)) {
                set2.add(elementoC);
            } auxC.remove();

        } return Iguales(set1,set2);
    }
}
