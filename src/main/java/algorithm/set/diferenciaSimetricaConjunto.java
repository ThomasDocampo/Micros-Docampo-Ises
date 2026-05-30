package algorithm.set;

import structure.definition.SetADT;
import structure.implementation.StaticSetADT;
import util.SetADTutil;

import java.util.Set;

import static util.SetADTutil.copy;

//Calcular la diferencia simétrica entre dos conjuntos A y B (definido en clase).
//Sin utilizar las operaciones unión, intersección y diferencia.
public class diferenciaSimetricaConjunto {
    public static void main(String[] args) {
        SetADT set = new StaticSetADT();
        set.add(1);
        set.add(2);
        set.add(3);

        SetADT set2 = new StaticSetADT();
        set2.add(3);
        set2.add(4);
        set2.add(5);

        System.out.println("La diferencia simetrica es: ");
        SetADTutil.print(diferenciaSimetrica(set, set2));
    }

    public static SetADT diferenciaSimetrica(SetADT set1, SetADT set2) {
        SetADT resultado = new StaticSetADT();

        SetADT aux1 = new StaticSetADT();
        SetADT aux2 = new StaticSetADT();

        copy(set1,aux1);
        while(!aux1.isEmpty()) {
            int numero = aux1.choose();
            aux1.remove(numero);
            if (!set2.exist(numero)) {
                resultado.add(numero);
            }
        }
        copy(set2,aux2);
        while(!aux2.isEmpty()) {
            int numero = aux2.choose();
            aux2.remove(numero);
            if (!set1.exist(numero)) {
                resultado.add(numero);
            }
        } return resultado;
    }
}
