package algorithm.stack;

import structure.definition.StackADT;
import structure.implementation.StaticStackADT;
import util.StackADTutil;

import static algorithm.stack.contarPila.contar;
import static algorithm.stack.copiarPila.Copiar;

//Repartir una Pila P en dos mitades M1 y M2 de elementos consecutivos,
//   respetando el orden. Asumir que la Pila P contiene un número par de elementos.//
public class mitadesPila {
    public static void main(String[] args) {
        StackADT stack = new StaticStackADT();
        stack.add(1);
        stack.add(2);
        stack.add(3);
        stack.add(4);
        stack.add(5);
        stack.add(6);

        StackADT m1 = new StaticStackADT();
        StackADT m2 = new StaticStackADT();
        mitadPila(stack,m1,m2);
        System.out.println("La pila m1 es: ");
        StackADTutil.print(m1);
        System.out.println("La pila m2 es: ");
        StackADTutil.print(m2);

    }
    public static void mitadPila(StackADT original, StackADT mitad1,StackADT mitad2) {
        StackADT aux = new StaticStackADT();

        Copiar(original,aux);
        int mitad = contar(aux)/2;
        int total = contar(aux);

        while (total>mitad){
            mitad2.add(aux.getElement());
            aux.remove();
            total --;
        }
        while(!aux.isEmpty()){
            mitad1.add(aux.getElement());
            aux.remove();
        }
    }
}
