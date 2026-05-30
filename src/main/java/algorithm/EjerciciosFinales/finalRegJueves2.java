package algorithm.EjerciciosFinales;

import structure.definition.SetADT;
import structure.implementation.StaticSetADT;

import static util.SetADTutil.print;

public class finalRegJueves2 {
    public static void main(String[] args) {
        SetADT conjunto1 = new StaticSetADT();
        SetADT conjunto2 = new StaticSetADT();

        conjunto1.add(1);
        conjunto1.add(5);
        conjunto1.add(8);

        conjunto2.add(3);
        conjunto2.add(5);
        conjunto2.add(8);

        SetADT resultado = setsEnComun(conjunto1, conjunto2, 6);

        System.out.println("Elementos en común y mayores a 4:");
        print(resultado);
    }

    public static SetADT setsEnComun(SetADT set1, SetADT set2, int min) {
        SetADT resultado = new StaticSetADT();
        setsEnComunRec(set1, set2, min, resultado);
        return resultado;
    }

    private static void setsEnComunRec(SetADT set1, SetADT set2, int min, SetADT resultado) {
        if (set1.isEmpty()) {
            return;
        }

        int elemento = set1.choose();
        set1.remove(elemento);

        if (set2.exist(elemento) && elemento > min) {
            resultado.add(elemento);
        }
        setsEnComunRec(set1, set2, min, resultado);
        set1.add(elemento);
    }
}