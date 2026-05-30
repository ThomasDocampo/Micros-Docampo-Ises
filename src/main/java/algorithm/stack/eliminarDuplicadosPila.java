package algorithm.stack;

import structure.definition.StackADT;
import structure.implementation.StaticStackADT;
import util.StackADTutil;

import static algorithm.stack.copiarPila.Copiar;
import static algorithm.stack.pasarPila.pasar;

//Eliminar de una Pila P las repeticiones de elementos, dejando un representante
//de cada uno de los elementos presentes originalmente. Se deberá respetar el
//orden original de los elementos, y en el caso de los repetidos se conservará el
//primero que haya ingresado en P.
public class eliminarDuplicadosPila {
    public static void main(String[] args) {
        StackADT stack = new StaticStackADT();
        stack.add(1);
        stack.add(2);
        stack.add(2);
        stack.add(3);
        stack.add(3);
        StackADTutil.print(stack);
        System.out.println("");
        eliminarDuplicados(stack);
        System.out.println("La pila sin duplicados es:");
        StackADTutil.print(stack);


    }

    public static void eliminarDuplicados(StackADT pilaConRepetidos) {
        StackADT aux = new StaticStackADT();
        StackADT pilaSinRepetidos = new StaticStackADT();
        pasar(pilaConRepetidos,aux);

        while (!aux.isEmpty()) {
            boolean encontrar = false;
            Copiar(pilaConRepetidos,pilaSinRepetidos);
            while (!pilaSinRepetidos.isEmpty()) {
                if(pilaSinRepetidos.getElement()==aux.getElement()){
                    encontrar = true;
                    break;
                }
                pilaSinRepetidos.remove();
            }
            if (!encontrar) {
                pilaConRepetidos.add(aux.getElement());
            }
            aux.remove();
        }
    }

}
