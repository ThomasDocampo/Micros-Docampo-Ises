package algorithm.EjerciciosFinales;

import structure.definition.SetADT;
import structure.definition.SimpleDictionaryADT;
import structure.implementation.StaticSetADT;
import structure.implementation.StaticSimpleDictionaryADT;


////diccionario simple que posee elementos cargados y un rango de valores min y max se pide que las claves esten dentro de
////ese rango y se pasen los valores a un conjunto.
public class finalRegViernes2 {

    public static void main (String[] args) {
        SimpleDictionaryADT dicSimple = new StaticSimpleDictionaryADT();
        dicSimple.add(1,2);
        dicSimple.add(3,4);
        dicSimple.add(5,6);
        dicSimple.add(4,8);

        SetADT resultado = new StaticSetADT();
        resultado = rangoClaves(dicSimple,2,6);
        print(resultado);
    }

    public static SetADT rangoClaves(SimpleDictionaryADT dicSimple, int min, int max) { //costo o(n)
        SetADT claves = dicSimple.getKeys();
        SetADT resultado = new StaticSetADT();

        return rangoClavesRecursivo(dicSimple, claves, min, max, resultado);
    }

    private static SetADT rangoClavesRecursivo(SimpleDictionaryADT dicSimple, SetADT claves, int min, int max, SetADT resultado) {//costo o(1)
        if (claves.isEmpty()) {
            return resultado;
        }
        int clave = claves.choose();
        claves.remove(clave);

        if (clave >= min && clave <= max) {
            int valor = dicSimple.get(clave);
            resultado.add(valor);
        }

        return rangoClavesRecursivo(dicSimple, claves, min, max, resultado);
    }

    public static void pasar(SetADT original, SetADT copia) {
        while(!original.isEmpty()) {
            int numero = original.choose();
            copia.add(numero);
            original.remove(numero);
        }
    }

    public static void copy(SetADT original, SetADT copia) {
        SetADT aux = new StaticSetADT();
        pasar(original,aux);
        while(!aux.isEmpty()) {
            int numero = aux.choose();

            copia.add(numero);
            original.add(numero);
            aux.remove(numero);
        }
    }
    public static void print(SetADT conjunto) {
        SetADT aux = new StaticSetADT();
        copy(conjunto,aux);
        while(!aux.isEmpty()) {
            int numero = aux.choose();
            System.out.print(numero + " ");
            aux.remove(numero);
        }
    }
}