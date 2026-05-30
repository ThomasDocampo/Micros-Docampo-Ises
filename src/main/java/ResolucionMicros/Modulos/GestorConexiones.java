package ResolucionMicros.Modulos;

import ResolucionMicros.ClasesBase.Terminal;
import structure.definition.GraphADT;

public class GestorConexiones {

    private GestorRutas gestorRutas;

    public GestorConexiones(GestorRutas gestorRutas) {
        this.gestorRutas = gestorRutas;
    }

    public void listarTerminales() {
        gestorRutas.listarTerminales();
    }

    public int contarSalidas(int terminalId) {
        GraphADT grafo = gestorRutas.getGrafo();
        Terminal[] terminales = gestorRutas.getTerminales();
        int cant = gestorRutas.getCantTerminales();
        int count = 0;
        for (int i = 0; i < cant; i++) {
            if (terminales[i] != null && grafo.existsEdge(terminalId, terminales[i].getId())) {
                count++;
            }
        }
        return count;
    }

    public int contarLlegadas(int terminalId) {
        GraphADT grafo = gestorRutas.getGrafo();
        Terminal[] terminales = gestorRutas.getTerminales();
        int cant = gestorRutas.getCantTerminales();
        int count = 0;
        for (int i = 0; i < cant; i++) {
            if (terminales[i] != null && grafo.existsEdge(terminales[i].getId(), terminalId)) {
                count++;
            }
        }
        return count;
    }

    public Terminal terminalMasSalidas() {
        Terminal[] terminales = gestorRutas.getTerminales();
        int cant = gestorRutas.getCantTerminales();
        Terminal mejor = null;
        int max = -1;
        for (int i = 0; i < cant; i++) {
            if (terminales[i] != null) {
                int salidas = contarSalidas(terminales[i].getId());
                if (salidas > max) {
                    max = salidas;
                    mejor = terminales[i];
                }
            }
        }
        if (mejor != null) {
            System.out.println("Terminal con más salidas: " + mejor.getTerminalString() + " (" + max + ")");
        }
        return mejor;
    }

    public Terminal terminalMasLlegadas() {
        Terminal[] terminales = gestorRutas.getTerminales();
        int cant = gestorRutas.getCantTerminales();
        Terminal mejor = null;
        int max = -1;
        for (int i = 0; i < cant; i++) {
            if (terminales[i] != null) {
                int llegadas = contarLlegadas(terminales[i].getId());
                if (llegadas > max) {
                    max = llegadas;
                    mejor = terminales[i];
                }
            }
        }
        if (mejor != null) {
            System.out.println("Terminal con más llegadas: " + mejor.getTerminalString() + " (" + max + ")");
        }
        return mejor;
    }

    public Terminal terminalMasConexiones() {
        Terminal[] terminales = gestorRutas.getTerminales();
        int cant = gestorRutas.getCantTerminales();
        Terminal mejor = null;
        int max = -1;
        for (int i = 0; i < cant; i++) {
            if (terminales[i] != null) {
                int total = contarSalidas(terminales[i].getId()) + contarLlegadas(terminales[i].getId());
                if (total > max) {
                    max = total;
                    mejor = terminales[i];
                }
            }
        }
        if (mejor != null) {
            System.out.println("Terminal con más conexiones: " + mejor.getTerminalString() + " (" + max + ")");
        }
        return mejor;
    }

    public GestorRutas getGestorRutas() {
        return gestorRutas;
    }

    public void setGestorRutas(GestorRutas gestorRutas) {
        this.gestorRutas = gestorRutas;
    }
}
