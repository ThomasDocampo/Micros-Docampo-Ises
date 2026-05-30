package algorithm.EjerciciosTipoParciall;

import structure.definition.QueueADT;
import structure.definition.SetADT;
import structure.definition.StackADT;
import structure.implementation.StaticQueueADT;
import structure.implementation.StaticSetADT;
import structure.implementation.StaticStackADT;
import util.QueueADTutil;
import util.StackADTutil;

import static util.SetADTutil.copy;

//Add elementos únicos  a un set, procesar los más antiguos en un queue
// y dsp los más recientes en un stack (que sean únicos ) y ver cuantos elementos quedaron afuera
public class tres {
    public static void main(String[] args) {
        SetADT Conjunto = new StaticSetADT();
        Conjunto.add(1);
        Conjunto.add(2);
        Conjunto.add(3);
        Conjunto.add(4);
        Conjunto.add(5);
        Conjunto.add(6);

        QueueADT colaResultado = new StaticQueueADT();
        StackADT pilaResultado = new StaticStackADT();

        ConjuntoAColaYPila(Conjunto,colaResultado,pilaResultado);
        QueueADTutil.print(colaResultado);

        System.out.println("");
        StackADTutil.print(pilaResultado);



    }

    public static void ConjuntoAColaYPila(SetADT conjunto, QueueADT colaAntiguos, StackADT pilaNuevos) {
        SetADT auxConjunto = new StaticSetADT();
        copy(conjunto, auxConjunto);

        int umbral = 3;
        int contadorTotal = 0;


        while (!auxConjunto.isEmpty()) {
            int elem = auxConjunto.choose();
            auxConjunto.remove(elem);

            if (contadorTotal < umbral) {
            colaAntiguos.add(elem);
            } else {
                pilaNuevos.add(elem);
            }
            contadorTotal++;
        }


    }
}
