package algorithm.Adicional;

import structure.definition.StackADT;
import structure.implementation.StaticStackADT;
import util.StackADTutil;

import static algorithm.stack.copiarPila.Copiar;

//Cree e inicialice las pilas MOD y DADA. Elimine de la pila DADA todos los elementos
//que sean iguales a los elementos de la pila MOD.
public class pila11 {
    public static void main (String[] args) {
        StackADT MOD = new StaticStackADT();
        StackADT DADA = new StaticStackADT();
        StackADT DADANueva = new StaticStackADT();
        MOD.add(1);
        MOD.add(2);

        DADA.add(1);
        DADA.add(3);
        DADA.add(4);

        igualesEn(MOD,DADA,DADANueva);
        StackADTutil.print(DADANueva);

    }

    public static void igualesEn (StackADT mod, StackADT dada,StackADT resultado) {
        StackADT auxMod = new StaticStackADT();
        StackADT auxDada = new StaticStackADT();

        Copiar(dada, auxDada);//lo copio la pila mas grande

        while (!auxDada.isEmpty()) {//recorro la auxiliar
            int valorAEliminar = auxDada.getElement();
            auxDada.remove();

            boolean estaEnMod= false;

            Copiar(mod,auxMod);

            while (!auxMod.isEmpty()) {
                if (auxMod.getElement() == valorAEliminar) {
                    estaEnMod = true;
                    break;
                } auxMod.remove();
            }
            if (!estaEnMod) {
                resultado.add(valorAEliminar);
            }

            }

        }
    }
