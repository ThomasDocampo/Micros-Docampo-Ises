package ResolucionMicros.ClasesBase;

public class MicroSemiCama extends Micro {

    public MicroSemiCama(int id, String patente) {
        super(id, patente);
    }

    @Override
    public String getTipo() {
        return "Semi-cama";
    }
}
