package algorithm.EjerciciosTipoParciall;


import structure.definition.SetADT;
import structure.implementation.StaticSetADT;

import static util.SetADTutil.copy;

//7)	Verificar si uno es un conjunto del otro
public class siete {
    public static void main(String[] args) {
        SetADT setA = new StaticSetADT();
        SetADT setB = new StaticSetADT();
        setA.add(1);
        setA.add(2);
        setA.add(3);

        setB.add(1);
        setB.add(2);

        boolean a= subconjunto(setA,setB);
        boolean b= subconjunto(setB,setA);

        System.out.println("SetA contiene a SetB?"+a);
        System.out.println("SetB contiene a Seta?"+b);
    }
    public static boolean subconjunto(SetADT grande, SetADT chico) {
        SetADT aux1 = new StaticSetADT();
        SetADT aux2 = new StaticSetADT();

        copy(chico,aux1);
        while (!aux1.isEmpty()) {
            int elemento = aux1.choose();
            aux1.remove(elemento);
            if (!grande.exist(elemento)) {
                return false;
            }
        }
        return true;
    }
}
