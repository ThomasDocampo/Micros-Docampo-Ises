package ResolucionMicros.Modulos;

import ResolucionMicros.ClasesBase.Micro;
import structure.definition.MultipleDictionaryADT;
import structure.definition.SimpleDictionaryADT;
import structure.implementation.DynamicSimpleDictionaryADT;
import structure.implementation.StaticMultipleDictionaryADT;

public class GestorFlota {

    private static final int MAX = 100;

    private Micro[] micros;
    private int cantMicros;
    private MultipleDictionaryADT asignaciones;
    private SimpleDictionaryADT disponibilidad;

    public GestorFlota() {
        this.micros = new Micro[MAX];
        this.cantMicros = 0;
        this.asignaciones = new StaticMultipleDictionaryADT();
        this.disponibilidad = new DynamicSimpleDictionaryADT();
    }

    public void agregarMicro(Micro micro) {
        micros[cantMicros] = micro;
        cantMicros++;
        disponibilidad.add(micro.getId(), 1);
    }

    public void asignarMicro(int microId, int viajeId) {
        if (isDisponible(microId)) {
            asignaciones.add(microId, viajeId);
            disponibilidad.add(microId, 0);
            System.out.println("Micro " + microId + " asignado al viaje " + viajeId);
        } else {
            System.out.println("Micro " + microId + " no disponible");
        }
    }

    public void liberarMicro(int microId) {
        disponibilidad.add(microId, 1);
        System.out.println("Micro " + microId + " liberado");
    }

    public boolean isDisponible(int microId) {
        return disponibilidad.get(microId) == 1;
    }

    public int[] getAsignaciones(int microId) {
        if (asignaciones.isEmpty() || !asignaciones.getKeys().exist(microId)) {
            return new int[0];
        }
        return asignaciones.get(microId);
    }

    public void listarMicros() {
        for (int i = 0; i < cantMicros; i++) {
            if (micros[i] != null) {
                String estado = isDisponible(micros[i].getId()) ? "Disponible" : "No disponible";
                System.out.println(micros[i].getMicroString() + " - " + estado);
            }
        }
    }

    public void microsConMasAsignaciones() {
        int maxAsig = 0;
        for (int i = 0; i < cantMicros; i++) {
            if (micros[i] != null) {
                int[] asig = getAsignaciones(micros[i].getId());
                if (asig.length > maxAsig) {
                    maxAsig = asig.length;
                }
            }
        }
        System.out.println("Micros con más asignaciones (" + maxAsig + "):");
        for (int i = 0; i < cantMicros; i++) {
            if (micros[i] != null) {
                if (getAsignaciones(micros[i].getId()).length == maxAsig) {
                    System.out.println(micros[i].getMicroString());
                }
            }
        }
    }

    public Micro getMicro(int id) {
        for (int i = 0; i < cantMicros; i++) {
            if (micros[i] != null && micros[i].getId() == id) {
                return micros[i];
            }
        }
        return null;
    }

    public Micro[] getMicros() {
        return micros;
    }

    public void setMicros(Micro[] micros) {
        this.micros = micros;
    }

    public int getCantMicros() {
        return cantMicros;
    }

    public void setCantMicros(int cantMicros) {
        this.cantMicros = cantMicros;
    }

    public MultipleDictionaryADT getAsignacionesDict() {
        return asignaciones;
    }

    public void setAsignacionesDict(MultipleDictionaryADT asignaciones) {
        this.asignaciones = asignaciones;
    }

    public SimpleDictionaryADT getDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(SimpleDictionaryADT disponibilidad) {
        this.disponibilidad = disponibilidad;
    }
}
