package algorithm.Adicional;

import structure.definition.StackADT;
import structure.implementation.StaticStackADT;
import util.StackADTutil;

import static algorithm.stack.copiarPila.Copiar;

//Cree e inicialice las pilas DADA, VALOR, PAR, IMPAR. Cargue la pila VALOR con al
//menos un valor. Determine si la cantidad de elementos de la pila DADA es par. Si es
//par, pase el elemento del tope de la pila VALOR a la pila PAR y sino páselo a la pila
//IMPAR.
public class pila12 {
    public static void main(String[] args) {
        StackADT DADA = new StaticStackADT();
        StackADT VALOR = new StaticStackADT();
        StackADT PAR = new StaticStackADT();
        StackADT IMPAR = new StaticStackADT();

        VALOR.add(1);
        VALOR.add(2);

        DADA.add(1);
        DADA.add(2);
        DADA.add(3);
        cargarPila(DADA,VALOR,PAR,IMPAR);
        StackADTutil.print(IMPAR);
        System.out.println("");
        StackADTutil.print(VALOR);
    }
    public static void cargarPila(StackADT dada, StackADT valor, StackADT par, StackADT impar){
        StackADT auxDada = new StaticStackADT();

        Copiar(dada,auxDada); //copio la original para trabajar con una auxiliar

        int elementosDada = 0; //inicializo el contador
        while (!auxDada.isEmpty()){
            elementosDada++; //si la auxiliar no esta vacia, cuento los elementos
            auxDada.remove(); }
        if (elementosDada % 2 == 0) { //si la cantidad de elementos es par, lo añado a pila par
                par.add(valor.getElement());
        } else { // si la cantidad de elementos es impar, lo añado a impar
                impar.add(valor.getElement());
        }
    }
}
