package algorithm.EjerciciosTipoParciall;


import structure.definition.StackADT;
import structure.implementation.StaticStackADT;
import util.StackADTutil;

import static algorithm.stack.copiarPila.Copiar;
import static algorithm.stack.pasarPila.pasar;

//Duplicar cada elemento de un stack de modo que aparezca dos veces consecutivamente
public class seis {
    public static void main(String[] args) {
        StackADT stack = new StaticStackADT();
        stack.add(1);
        stack.add(2);
        stack.add(3);

        duplicarAdd(stack);
        StackADTutil.print(stack);
    }
    public static void duplicarAdd(StackADT pila){
        StackADT aux = new StaticStackADT();

        pasar(pila,aux);
        StackADT auxDoble = new StaticStackADT();

        while (!aux.isEmpty()) {
            int elem = aux.getElement();
            auxDoble.add(elem);
            auxDoble.add(elem);
            aux.remove();
        }
        while (!auxDoble.isEmpty()) {
            pila.add(auxDoble.getElement());
            auxDoble.remove();
        }
    }
}
