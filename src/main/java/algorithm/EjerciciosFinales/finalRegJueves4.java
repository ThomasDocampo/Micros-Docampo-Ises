package algorithm.EjerciciosFinales;


import structure.definition.PriorityQueueADT;
import structure.implementation.StaticPriorityQueueADT;

import static util.PriorityQueueADTutil.print;

//pasar dos colas con prioridad a otra solo los valores que sean mismo valor y misma prioridad.
public class finalRegJueves4 {
    public static void main(String[] args) {
        PriorityQueueADT colaPrioridad1 = new StaticPriorityQueueADT();
        PriorityQueueADT colaPrioridad2 = new StaticPriorityQueueADT();

        colaPrioridad1.add(1,2);
        colaPrioridad2.add(2,3);

        colaPrioridad2.add(1,2);
        colaPrioridad2.add(3,2);

        PriorityQueueADT resultado = mismoValorYMismaPrioridad(colaPrioridad1, colaPrioridad2);

        print(resultado);
    }

    public static PriorityQueueADT mismoValorYMismaPrioridad(PriorityQueueADT cola1, PriorityQueueADT cola2) {
        PriorityQueueADT aux1 = new StaticPriorityQueueADT();
        PriorityQueueADT aux2 = new StaticPriorityQueueADT();
        PriorityQueueADT resultado = new StaticPriorityQueueADT();

        while (!cola1.isEmpty()) {
            int valor1 = cola1.getElement();
            int prioridad1 = cola1.getPriority();

            aux1.add(valor1, prioridad1);

            while (!cola2.isEmpty()) {
                int valor2 = cola2.getElement();
                int prioridad2 = cola2.getPriority();

                aux2.add(valor2, prioridad2);
                if (valor1 == valor2 && prioridad1 == prioridad2) {
                    resultado.add(valor1, prioridad1);
                }

                cola2.remove();
            }

            // Restauramos cola2 a su estado original
            while (!aux2.isEmpty()) {
                cola2.add(aux2.getElement(), aux2.getPriority());
                aux2.remove();
            }

            cola1.remove();
        }

        // Restauramos cola1 a su estado original
        while (!aux1.isEmpty()) {
            cola1.add(aux1.getElement(), aux1.getPriority());
            aux1.remove();
        }

        return resultado;
    }
}
