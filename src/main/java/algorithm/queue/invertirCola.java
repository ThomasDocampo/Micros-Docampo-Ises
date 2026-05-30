package algorithm.queue;

import structure.definition.QueueADT;
import structure.implementation.StaticQueueADT;
import util.QueueADTutil;

//Invertir el contenido de una Cola (NO pueden usarse Pilas auxiliares)//
public class invertirCola {
    public static void main(String[] args) {
        QueueADT original = new StaticQueueADT();
        original.add(1);
        original.add(2);
        original.add(3);
        QueueADTutil.print(original);
        System.out.println("");
        QueueADT colaInvertida = new StaticQueueADT();
        invertir (original,colaInvertida);
        QueueADTutil.print(colaInvertida);

    }
    public static void invertir(QueueADT original,QueueADT invertida) {
        if (original.isEmpty()) return;
        int element = original.getElement();
        original.remove();

        invertir(original,invertida); // saca los elementos uno por uno y los mete a invertida.
        invertida.add(element);
    }
}
