package algorithm.stack;

import structure.definition.StackADT;
import structure.implementation.StaticStackADT;
import util.StackADTutil;

import static algorithm.stack.copiarPila.Copiar;
import static algorithm.stack.pasarPila.pasar;


//*Comprobar si una Pila P es capicúa (el elemento del tope es igual al de la base, el //
// segundo igual al anteúltimo, etc.) //
public class capicuaPila {
    public static void main(String[] args) {
        StackADT p = new StaticStackADT();
        p.add(3);
        p.add(1);
        p.add(2);
        p.add(2);
        p.add(1);
        p.add(3);

        System.out.println("la pila es capicua? "+capicua(p));

    }
    public static boolean capicua(StackADT original) {
    boolean capicua = true;
    StackADT aux = new StaticStackADT();
    StackADT p = new StaticStackADT();
    Copiar(original,aux);
    pasar(aux,p); //p es original invertida!!! me sirve para comparar ahora con original//
    Copiar(original,aux); //aca con aux puedo comparar el tope de la original con el tope de p//
        while (!p.isEmpty()) {
            if (p.getElement() != aux.getElement()) {
                capicua = false;
                break;
            }
            aux.remove();
            p.remove();
        }
        return capicua;
    }



}
