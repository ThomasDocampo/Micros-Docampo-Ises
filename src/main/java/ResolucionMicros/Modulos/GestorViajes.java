package ResolucionMicros.Modulos;

import ResolucionMicros.ClasesBase.Viaje;
import structure.definition.PriorityQueueADT;
import structure.implementation.DynamicPriorityQueueADT;

public class GestorViajes {

    private static final int MAX = 100;

    private Viaje[] viajes;
    private int cantViajes;
    private PriorityQueueADT cola;

    public GestorViajes() {
        this.viajes = new Viaje[MAX];
        this.cantViajes = 0;
        this.cola = new DynamicPriorityQueueADT();
    }

    public void agregarViaje(int id, int origenId, int destinoId, int microId, String fecha, int prioridad) {
        viajes[cantViajes] = new Viaje(id, origenId, destinoId, microId, fecha, prioridad);
        cantViajes++;
        cola.add(id, prioridad);
    }

    public Viaje procesarSiguiente() {
        if (cola.isEmpty()) {
            System.out.println("No hay viajes pendientes");
            return null;
        }
        int id = cola.getElement();
        cola.remove();
        Viaje v = getViaje(id);
        if (v != null) {
            System.out.println("Procesando: " + v.ViajeEnString());
        }
        return v;
    }

    public void modificarPrioridad(int viajeId, int nuevaPrioridad) {
        PriorityQueueADT nueva = new DynamicPriorityQueueADT();
        while (!cola.isEmpty()) {
            int id = cola.getElement();
            int prio = cola.getPriority();
            cola.remove();
            if (id == viajeId) {
                nueva.add(id, nuevaPrioridad);
                Viaje v = getViaje(viajeId);
                if (v != null) v.setPrioridad(nuevaPrioridad);
            } else {
                nueva.add(id, prio);
            }
        }
        this.cola = nueva;
    }

    public void reprogramarViaje(int viajeId, String nuevaFecha) {
        Viaje v = getViaje(viajeId);
        if (v != null) {
            v.setFecha(nuevaFecha);
            System.out.println("Viaje " + viajeId + " reprogramado para " + nuevaFecha);
        } else {
            System.out.println("Viaje " + viajeId + " no encontrado");
        }
    }

    public void listarPendientes() {
        if (cola.isEmpty()) {
            System.out.println("No hay viajes pendientes");
            return;
        }
        PriorityQueueADT copia = new DynamicPriorityQueueADT();
        System.out.println("Viajes pendientes:");
        while (!cola.isEmpty()) {
            int id = cola.getElement();
            int prio = cola.getPriority();
            Viaje v = getViaje(id);
            if (v != null) System.out.println(v.ViajeEnString());
            cola.remove();
            copia.add(id, prio);
        }
        while (!copia.isEmpty()) {
            cola.add(copia.getElement(), copia.getPriority());
            copia.remove();
        }
    }

    public Viaje getViaje(int id) {
        for (int i = 0; i < cantViajes; i++) {
            if (viajes[i] != null && viajes[i].getId() == id) {
                return viajes[i];
            }
        }
        return null;
    }

    public Viaje[] getViajes() {
        return viajes;
    }

    public void setViajes(Viaje[] viajes) {
        this.viajes = viajes;
    }

    public int getCantViajes() {
        return cantViajes;
    }

    public void setCantViajes(int cantViajes) {
        this.cantViajes = cantViajes;
    }

    public PriorityQueueADT getCola() {
        return cola;
    }

    public void setCola(PriorityQueueADT cola) {
        this.cola = cola;
    }
}
