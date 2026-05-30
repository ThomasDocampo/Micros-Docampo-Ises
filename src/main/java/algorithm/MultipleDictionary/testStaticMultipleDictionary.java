package algorithm.MultipleDictionary;

import structure.definition.MultipleDictionaryADT;
import structure.definition.SetADT;
import structure.implementation.StaticMultipleDictionaryADT;
import util.SetADTutil;

public class testStaticMultipleDictionary {
    public static void main(String[] args) {
        MultipleDictionaryADT dictionary = new StaticMultipleDictionaryADT();
        dictionary.add(1, 1);
        dictionary.add(2, 2);
        dictionary.add(2, 3);
        dictionary.add(3, 3);

        print(dictionary);

        System.out.println("El conjunto de keys del diccionario multiple es: ");
        SetADTutil.print(dictionary.getKeys());

        int[] valor = dictionary.get(2);
        System.out.println("");
        System.out.print("Los valores asociados a la clave son: ");
        for (int v : valor) {
            System.out.print(v + " ");
        }
    }
    public static MultipleDictionaryADT copy(MultipleDictionaryADT dictionary) {
        if (dictionary.isEmpty()) {
            return new StaticMultipleDictionaryADT();
        }

        MultipleDictionaryADT copy = new StaticMultipleDictionaryADT();
        SetADT keys = dictionary.getKeys();

        while (!keys.isEmpty()) {
            int key = keys.choose();
            int[] values = dictionary.get(key);

            for (int value : values) {
                copy.add(key, value);
            }

            keys.remove(key);
        }

        return copy;
    }
    public static void print(MultipleDictionaryADT dictionary) {
        MultipleDictionaryADT copy = copy(dictionary);

        if (copy.isEmpty()) {
            System.out.println("El diccionario está vacío.");
            return;
        }

        SetADT keys = copy.getKeys();
        System.out.println("Contenido del diccionario:");

        while (!keys.isEmpty()) {
            int key = keys.choose();
            int[] values = dictionary.get(key);
            System.out.print("Clave " + key + ": ");

            if (values.length == 0) {
                System.out.println("Sin valores.");
            } else {
                // Imprimimos manualmente el array
                System.out.print("[");
                for (int i = 0; i < values.length; i++) {
                    System.out.print(values[i]);
                    if (i < values.length - 1) {
                        System.out.print(", ");
                    }
                }
                System.out.println("]");
            }

            keys.remove(key);
        }
    }

}
