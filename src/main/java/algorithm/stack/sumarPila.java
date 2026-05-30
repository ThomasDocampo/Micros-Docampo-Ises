package algorithm.stack;
import structure.definition.StackADT;
import structure.implementation.StaticStackADT;
//sumar los elementos de una pila)
public class sumarPila {
    public static void main(String[] args) {
        StackADT stack = new StaticStackADT();
        stack.add(1);
        stack.add(2);
        stack.add(3);
        stack.add(4);
        System.out.println("La suma de los elementos de la pila es: "+sumarPila(stack));
    }
    public static int sumarPila(StackADT stack) {
        StackADT aux = new StaticStackADT();
        int suma = 0;
        while (!stack.isEmpty()) { //Ahora me falta llenar denuevo la original!
            aux.add(stack.getElement());
            suma = suma + aux.getElement();
            stack.remove();
        }
        while (!aux.isEmpty()) {
            stack.add(aux.getElement());
            aux.remove();
        }
        return suma;
    }
}
