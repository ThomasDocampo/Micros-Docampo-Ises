package algorithm.Adicional;

import structure.definition.StackADT;
import structure.implementation.StaticStackADT;
import util.StackADTutil;

// Cree e inicialice las pilas POZO, JUG1, JUG2. Reparta los elementos de la pila
//POZO en las pilas JUG1 y JUG2 en forma alternativa.La pila POZO puede contener:
//una cantidad par de elementos, una cantidad impar de elementos o ningún
//elemento.
public class pila10 {
    public static void main(String[] args) {
        StackADT POZO = new StaticStackADT();
        StackADT JUG1 = new StaticStackADT();
        StackADT JUG2 = new StaticStackADT();

        POZO.add(1);
        POZO.add(2);
        POZO.add(3);
        POZO.add(4);
        POZO.add(5);
        POZO.add(6);
        Repartir(POZO,JUG1,JUG2);

        System.out.println("Las cartas de JUG1 son:");
        StackADTutil.print(JUG1);
        System.out.println("Las cartas de JUG2 son:");
        StackADTutil.print(JUG2);
    }
    public static void Repartir(StackADT pozo, StackADT jug1, StackADT jug2){
        boolean repartir = true;
        while (!pozo.isEmpty()){
            if (repartir){
                jug1.add(pozo.getElement());
            } else {
                jug2.add(pozo.getElement());
            }
            pozo.remove();
            repartir = !repartir;

        }
    }
}
