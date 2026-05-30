package algorithm.Adicional;

import structure.definition.StackADT;
import structure.implementation.StaticStackADT;
import util.StackADTutil;

import static algorithm.stack.copiarPila.Copiar;
import static algorithm.stack.pasarPila.pasar;

// Cree e inicialice la pila DADA. Pase el primer elemento de la pila DADA a su última
//posición, dejando los restantes elementos en el orden original.
public class pila13 {
    public static void main(String[] args) {
        StackADT DADA = new StaticStackADT();
        DADA.add(1);
        DADA.add(2);
        DADA.add(3);
        DADA.add(4);

        StackADTutil.print(DADA);

        System.out.println("La pila menos el ultimo elemento y puesto al final es: ");
        pasarElemento(DADA);
        StackADTutil.print(DADA);
    }
    public static void pasarElemento(StackADT dada) {
        StackADT aux = new StaticStackADT();

        int primerElemento = dada.getElement(); //COMO NO ESTA EN UN WHILE, NO RECORRE, SOLO AGARRA EL TOPE!
        dada.remove();

        pasar(dada,aux); //LOS 3 ELEMENTOS MENOS EL REMOVIDO SON PASADOS A UNA AUXILIAR INVERTIDA!
        dada.add(primerElemento); //añado el primer elemento arriba

        pasar(aux,dada); 
    }

}
