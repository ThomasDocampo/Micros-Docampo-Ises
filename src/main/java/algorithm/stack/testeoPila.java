package algorithm.stack;

import structure.definition.StackADT;
import structure.implementation.StaticStackADT;
import util.StackADTutil;

import static algorithm.stack.copiarPila.Copiar;
import static util.StackADTutil.copy;

public class testeoPila {
    public static void main(String[] args) {
        StackADT p = new StaticStackADT();
        p.add(1);
        p.add(2);
        p.add(3);
        StackADTutil.print(p);
        System.out.println("La pila copiada con el metodo del profe es: ");
        copy(p);
        StackADTutil.print(p);
        StackADT aux = new StaticStackADT();
        System.out.println("La pila copiada con el metodo mio es: ");
        Copiar(p,aux);
        StackADTutil.print(p);

    }
}
