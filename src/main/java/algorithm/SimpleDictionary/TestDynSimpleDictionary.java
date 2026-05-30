package algorithm.SimpleDictionary;

import structure.definition.SetADT;
import structure.definition.SimpleDictionaryADT;
import structure.implementation.DynamicSetADT;
import structure.implementation.DynamicSimpleDictionaryADT;
import structure.implementation.StaticSetADT;
import structure.implementation.StaticSimpleDictionaryADT;
import util.SetADTutil;

public class TestDynSimpleDictionary {
    public static void main(String[] args) {
        //prueba si funciona la implementacion dinamica
        SimpleDictionaryADT dictionary = new DynamicSimpleDictionaryADT();
        dictionary.add(1,2);
        dictionary.add(2,3);
        dictionary.add(3,4);

        print(dictionary);

        System.out.println("el conjunto de claves son: ");
        dictionary.getKeys();
        SetADTutil.print(dictionary.getKeys());

        System.out.println("");
        int elem= dictionary.get(2);
        System.out.println("El elemento de la llave del diccionario seleccionado es: "+elem);
    }

    public static void print(SimpleDictionaryADT dictionary) {
        SimpleDictionaryADT copy = copy(dictionary);
        SetADT keys = dictionary.getKeys();
        while (!keys.isEmpty()) {
            int key = keys.choose();
            System.out.println(key + "\t" + dictionary.get(key));
            keys.remove(key);
        }
    }

    public static SimpleDictionaryADT copy(SimpleDictionaryADT dictionary) {
        SimpleDictionaryADT aux = new DynamicSimpleDictionaryADT();

        SetADT keys = dictionary.getKeys();
        SetADT tempKeys = copy(keys);

        while (!tempKeys.isEmpty()) {
            int key = tempKeys.choose();
            tempKeys.remove(key);
            int value = dictionary.get(key);
            aux.add(key, value);
        }

        return aux;
    }

    public static SetADT copy(SetADT set) {
        SetADT aux = new DynamicSetADT();
        SetADT aux2 = new DynamicSetADT();

        while (!set.isEmpty()) {
            int element = set.choose();

            aux.add(element);
            aux2.add(element);

            set.remove(element);
        }

        while (!aux2.isEmpty()) {
            int element = aux2.choose();
            set.add(element);
            aux2.remove(element);
        }

        return aux;
    }


}
