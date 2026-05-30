package algorithm.stack;
import structure.definition.StackADT;
import structure.implementation.StaticStackADT;
import util.StackADTutil;

// 2.a - Pasar una Pila a otra (dejándola en orden inverso)
public class pasarPila {

    public static void main(String []args) {
        StackADT original = new StaticStackADT();
        original.add(1);
        original.add(2);
        original.add(3);
        StackADTutil.print(original); //si es inverso, debe dar lo contario a esto//
        System.out.println("");
        StackADT inverted = new StaticStackADT();
        pasar(original, inverted);
        StackADTutil.print(inverted); //AL PASAR QUEDA INVERSA!!!!!
    }

    public static void pasar(StackADT source, StackADT destination) {
        while (!source.isEmpty()) {
            destination.add(source.getElement());
            source.remove();
        }
    }

}
