package ResolucionMicros.ClasesBase;

public class MicroEjecutivo extends Micro {

    public MicroEjecutivo(int id, String patente) {
        super(id, patente);
    }

    @Override
    public String getTipo() {
        return "Ejecutivo";
    }
}
