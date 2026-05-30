package algorithm.stack;
import structure.definition.StackADT;
import structure.implementation.StaticStackADT;
import util.StackADTutil;


/* contar los elementos de una pila */
public class contarPila {
    public static void main(String[] args) {
        StackADT original = new StaticStackADT();
        original.add(1);
        original.add(2);
        original.add(3);
        original.add(4);
        System.out.println("La cantidad de elementos es: "+contar(original));
    }
    public static int contar(StackADT stack) {
        StackADT aux = new StaticStackADT();
        int contador = 0;
        while (!stack.isEmpty()) {
            aux.add(stack.getElement());
            contador++;
            stack.remove();
        }
        while (!aux.isEmpty()) {
            stack.add(aux.getElement());
            aux.remove();
        }
        return contador;
    }

}
