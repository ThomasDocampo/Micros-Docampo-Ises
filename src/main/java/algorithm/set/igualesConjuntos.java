package algorithm.set;

import structure.definition.SetADT;
import structure.implementation.StaticSetADT;

import static algorithm.set.cardinalidadSet.Cardinalidad;
import static util.SetADTutil.copy;

//Determinar si dos conjuntos son iguales.
public class igualesConjuntos {
    public static void main(String[] args) {
        SetADT set1 = new StaticSetADT();
        set1.add(1);
        set1.add(2);
        set1.add(3);
        set1.add(4);
        set1.add(5);

        SetADT set2 = new StaticSetADT();
        set2.add(1);
        set2.add(2);
        set2.add(3);
        set2.add(4);
        set2.add(5);

        Iguales(set1, set2);
        System.out.println("Los conjuntos son iguales? "+Iguales(set1, set2));

    }
    public static boolean Iguales(SetADT set1, SetADT set2) {
        SetADT aux = new StaticSetADT();
        SetADT aux2 = new StaticSetADT();
        copy(set1,aux);
        copy(set2,aux2);
        int car1= Cardinalidad(aux);
        int car2= Cardinalidad(aux2);

        //primero verifico que tengan la misma cardinalidad ambos,
        if (car1 != car2) {
            return false;
        }
        while (!aux.isEmpty()) {
            int num = aux.choose();
            aux.remove(num);

            if (!aux2.exist(num)) {
                return false ;
            }
            else {
                aux2.remove(num);
            }
        } return aux2.isEmpty();
    }
}
