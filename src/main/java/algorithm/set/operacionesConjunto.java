package algorithm.set;

import structure.definition.SetADT;
import structure.implementation.StaticSetADT;
import util.SetADTutil;

import static util.SetADTutil.copy;

//Escribir los métodos externos al TDA que implementan las operaciones intersección, unión y
//diferencia.
public class operacionesConjunto {
    public static void main (String[] args) {
        SetADT set = new StaticSetADT();
        set.add(1);
        set.add(2);
        set.add(3);

        SetADT set2 = new StaticSetADT();
        set2.add(4);
        set2.add(3);
        set2.add(5);

        interseccion(set, set2);
        System.out.println("Interseccion: ");
        SetADTutil.print(interseccion(set, set2));
        System.out.println("");
        System.out.println("union: ");
        SetADTutil.print(union(set, set2));
        System.out.println("");
        System.out.println("diferencia: ");
        SetADTutil.print(diferencia(set, set2));

    }

    public static SetADT interseccion (SetADT set1, SetADT set2) {
        SetADT resultado = new StaticSetADT();
        SetADT aux = new StaticSetADT();

        copy(set1,aux);
        while (!aux.isEmpty()) {
            int elemento1 = aux.choose();
            aux.remove(elemento1);

            if (set2.exist(elemento1)) {
                resultado.add(elemento1);
            }
        } return resultado;
    }
    public static SetADT union (SetADT set1, SetADT set2) {
        SetADT resultado = new StaticSetADT();

        copy(set1,resultado);
        copy(set2,resultado);
        return resultado;
    }
    public static SetADT diferencia(SetADT set1, SetADT set2) {
        SetADT resultado = new StaticSetADT();
        SetADT aux = new StaticSetADT();
        copy(set1,aux);

        while (!aux.isEmpty()) {
            int elemento1 = aux.choose();
            aux.remove(elemento1);

            if (set2.exist(elemento1)) {
                aux.remove(elemento1);
            } else {
                resultado.add(elemento1);
            }

        } return resultado;
    }
}
