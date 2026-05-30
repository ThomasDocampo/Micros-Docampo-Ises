package algorithm.Adicional;

import structure.definition.QueueADT;
import structure.definition.StackADT;
import structure.implementation.StaticQueueADT;
import structure.implementation.StaticStackADT;

import static algorithm.queue.invertirCola.invertir;
import static algorithm.queue.pasarCola.pasar;
import static util.QueueADTutil.copy;

//Dada una cola, verifica si es un palíndromo utilizando una pila. Una cola es un
//palíndromo si se lee igual de izquierda a derecha que de derecha a izquierda. Por
//ejemplo, C = [1, 2, 3, 2, 1] es un palíndromo.
public class cola23 {
    public static void main(String[] args) {
        QueueADT cola = new StaticQueueADT();


        cola.add(1);
        cola.add(2);
        cola.add(3);
        cola.add(2);
        cola.add(1);
        System.out.println(palindromo(cola));
    }
    public static boolean palindromo(QueueADT c){
        QueueADT auxCola = new StaticQueueADT();
        StackADT auxPila = new StaticStackADT();
        boolean palindromo = true;

        copy(c,auxCola); //copiamos para preservar c
        QueueADT auxCola2 = new StaticQueueADT();
        copy(auxCola,auxCola2);
        while (!auxCola.isEmpty()) {
            auxPila.add(auxCola.getElement());
            auxCola.remove();
        } //paso todos los elementos de la auxiliar a una pila para invertirla!
        while (!auxPila.isEmpty()) {
            if (auxCola2.getElement() != auxPila.getElement()) {
                palindromo = false;
                break;
            }
            auxPila.remove();
            auxCola2.remove();
        }
        return palindromo;
    }

}
