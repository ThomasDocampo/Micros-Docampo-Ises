package algorithm.SimpleDictionary;

import structure.definition.SetADT;
import structure.definition.SimpleDictionaryADT;
import structure.implementation.StaticSetADT;
import structure.implementation.StaticSimpleDictionaryADT;
import util.SetADTutil;

public class TestSimpleDictionary {
    public static void main(String[] args) {
        SimpleDictionaryADT dic = new StaticSimpleDictionaryADT();
        dic.add(1,2);
        dic.add(3,4);
        dic.add(5,6);
        print(dic);

        System.out.println("el conjunto de claves es: ");
        SetADT keys = dic.getKeys(); // guardamos el resultado
        SetADTutil.print(keys);// imprimimos el conjunto

        System.out.println("");

        System.out.println("el elemento de la key ingresada es es:");
        int value = dic.get(1);      // obtenemos el valor asociado a la clave 1
        System.out.println(value);// lo imprimimos

        System.out.println("el nuevo diccionario sin el elemento removido es: ");
        dic.remove(1);
        print(dic);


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
        SimpleDictionaryADT aux = new StaticSimpleDictionaryADT();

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
        SetADT aux = new StaticSetADT();
        SetADT aux2 = new StaticSetADT();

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
