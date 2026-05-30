package algorithm.set;
//Calcular la cardinalidad (cantidad de elementos) de un conjunto.
import structure.definition.SetADT;
import structure.implementation.StaticSetADT;
import util.SetADTutil;


import static util.SetADTutil.copy;

public class cardinalidadSet {
    public static void main (String[] args) {
        SetADT set1 = new StaticSetADT();
        set1.add(1);
        set1.add(2);
        set1.add(3);
        int cantidad=Cardinalidad(set1);
        System.out.println("La cantidad de elementos es: "+ cantidad);

    }
    public static int Cardinalidad(SetADT set1) {
        SetADT aux = new StaticSetADT();

        copy(set1,aux);
        int contador = 0;
        while (!aux.isEmpty()) {
            int num = aux.choose();
            aux.remove(num);
            contador++;
        }
        return contador;
    }
}
