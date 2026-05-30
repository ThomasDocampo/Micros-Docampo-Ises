package algorithm.Adicional;

import structure.definition.StackADT;
import structure.implementation.StaticStackADT;
import util.StackADTutil;

import static algorithm.stack.copiarPila.Copiar;
import static algorithm.stack.pasarPila.pasar;

//Cree e inicialice la pila DADA con al menos 4 elementos. Intercambie la mitad
//superior con la mitad inferior de la pila.
public class pila20 {
    public static void main(String[] args) {
        StackADT DADA  = new StaticStackADT();
        StackADT resultado = new StaticStackADT();
        DADA.add(1);
        DADA.add(2);
        DADA.add(3);
        DADA.add(4);
        DADA.add(5);
        DADA.add(6);
        StackADTutil.print(DADA);

        System.out.println("");

        intercambiar(DADA, resultado);
        StackADTutil.print(resultado);

    }
    public static void intercambiar(StackADT pila, StackADT resultado){
        StackADT aux = new StaticStackADT();
        StackADT mitad1 = new StaticStackADT();
        StackADT mitad2 = new StaticStackADT();
        pasar(pila,aux);

        int total = contarPila(pila);
        int mitadPila = total/2;
        int contador = 0;

        while (!aux.isEmpty()) {
            contador ++;
            if (contador <= mitadPila) {
                mitad1.add(aux.getElement());
            } else {
                mitad2.add(aux.getElement());
            } aux.remove();

        }
        while (!mitad2.isEmpty()) {
            resultado.add(mitad2.getElement());
            mitad2.remove();
        }
        while (!mitad1.isEmpty()) {
            resultado.add(mitad1.getElement());
            mitad1.remove();
        }

    }
    public static int contarPila(StackADT pila){
        StackADT aux = new StaticStackADT();
        Copiar(pila,aux);
        int contador = 0;

        while(!aux.isEmpty()){
            contador ++;
            aux.remove();
        }
        return contador;
    }
}
