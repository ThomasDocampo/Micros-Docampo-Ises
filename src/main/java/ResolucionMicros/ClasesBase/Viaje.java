package ResolucionMicros.ClasesBase;

public class Viaje {

    private int id;
    private int origenId;
    private int destinoId;
    private int microId;
    private String fecha;
    private int prioridad;

    public Viaje(int id, int origenId, int destinoId, int microId, String fecha, int prioridad) {
        this.id = id;
        this.origenId = origenId;
        this.destinoId = destinoId;
        this.microId = microId;
        this.fecha = fecha;
        this.prioridad = prioridad;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getOrigenId() {
        return origenId;
    }

    public void setOrigenId(int origenId) {
        this.origenId = origenId;
    }

    public int getDestinoId() {
        return destinoId;
    }

    public void setDestinoId(int destinoId) {
        this.destinoId = destinoId;
    }

    public int getMicroId() {
        return microId;
    }

    public void setMicroId(int microId) {
        this.microId = microId;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(int prioridad) {
        this.prioridad = prioridad;
    }



    public String ViajeEnString() {
        return "Viaje #" + id + " [" + origenId + "->" + destinoId + "] " + fecha + " prioridad=" + prioridad;
     }
}


