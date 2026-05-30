package ResolucionMicros.ClasesBase;

public class MicroCama extends Micro {

    public MicroCama(int id, String patente) {
        super(id, patente);
    }

    @Override
    public String getTipo() {
        return "Cama";
    }
}
