package algorithm.stack;
import structure.definition.StackADT;
import structure.implementation.StaticStackADT;
import util.StackADTutil;

//2.b copiar una pila en otra(dejandola en el mismo orden que la original)
public class copiarPila {
    public static void main(String[] args) {
        StackADT original = new StaticStackADT();
        original.add(1);
        original.add(2);
        original.add(3);
        StackADTutil.print(original);

        System.out.println("");
        StackADT copia = new StaticStackADT();
        Copiar(original,copia);
        StackADTutil.print(copia);
    }
    public static void Copiar(StackADT original,StackADT copia) {
        StackADT aux = new StaticStackADT();
        while (!original.isEmpty()) {
            aux.add(original.getElement());
            original.remove();
        }
        while (!aux.isEmpty()) {
            original.add(aux.getElement());
            copia.add(aux.getElement());
            aux.remove();
        }

    }

}
