package algorithm.set;

import structure.definition.SetADT;
import structure.implementation.StaticSetADT;
import util.SetADTutil;

import static algorithm.set.operacionesConjunto.*;
import static util.SetADTutil.copy;

//Calcular la diferencia simétrica entre dos conjuntos A y B (definido en clase).
// Utilizando las operaciones unión, intersección y diferencia.

public class difSimetricaOpConjunto {
    public static void main(String[] args) {
        SetADT set1 = new StaticSetADT();
        set1.add(1);
        set1.add(2);
        set1.add(3);

        SetADT set2 = new StaticSetADT();
        set2.add(3);
        set2.add(4);
        set2.add(5);

        SetADTutil.print(difSimetrica(set1, set2));

    }
    public static SetADT difSimetrica(SetADT conj1,SetADT conj2) {
        SetADT resultado = new StaticSetADT();

        SetADT aux = new StaticSetADT();
        copy(conj1,aux);

        SetADT aux2 = new StaticSetADT();
        copy(conj2,aux2);

        SetADT diferencia1 = diferencia(aux,aux2);
        SetADT diferencia2 = diferencia(aux2,aux);
        return union(diferencia1, diferencia2);
    }
}
