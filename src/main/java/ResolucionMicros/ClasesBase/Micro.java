package ResolucionMicros.ClasesBase;

public abstract class Micro {

    private int id;
    private String patente;
    private boolean disponible;

    public Micro(int id, String patente) {
        this.id = id;
        this.patente = patente;
        this.disponible = true;
    }

    public abstract String getTipo();
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }




    public String getMicroString() {
        return patente + " (" + getTipo() + ")";
    }
}
