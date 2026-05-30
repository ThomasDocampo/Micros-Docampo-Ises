package algorithm.Adicional;


import structure.definition.QueueADT;
import structure.definition.StackADT;
import structure.implementation.StaticQueueADT;
import structure.implementation.StaticStackADT;
import util.StackADTutil;

//Cree e inicialice la cola ORIGEN y la pila DESTINO. Cargue la cola ORIGEN y pase
//los elementos de la cola ORIGEN a la pila DESTINO.
public class cola24 {
    public static void main(String[] args) {
        QueueADT ORIGEN = new StaticQueueADT();
        StackADT DESTINO = new StaticStackADT();

        ORIGEN.add(1);
        ORIGEN.add(2);
        ORIGEN.add(3);

        PasarCoAPi(ORIGEN,DESTINO);
        StackADTutil.print(DESTINO);

    }
    public static void PasarCoAPi(QueueADT cola,StackADT pila){
        while(!cola.isEmpty()){
            pila.add(cola.getElement());
            cola.remove();
        }
    }
}
