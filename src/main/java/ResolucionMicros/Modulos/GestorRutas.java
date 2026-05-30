package ResolucionMicros.Modulos;

import ResolucionMicros.ClasesBase.Terminal;
import structure.definition.GraphADT;
import structure.definition.SetADT;
import structure.implementation.DynamicGraphADT;
import structure.implementation.DynamicSetADT;

public class GestorRutas {

    private static final int MAX = 100;

    private Terminal[] terminales;
    private int cantTerminales;
    private GraphADT grafo;

    public GestorRutas() {
        this.terminales = new Terminal[MAX];
        this.cantTerminales = 0;
        this.grafo = new DynamicGraphADT();
    }

    public void agregarTerminal(int id, String codigo, String descripcion) {
        terminales[cantTerminales] = new Terminal(id, codigo, descripcion);
        cantTerminales++;
        grafo.addVertx(id);
    }

    public void agregarRuta(int origenId, int destinoId, int distancia) {
        if (!grafo.existsEdge(origenId, destinoId)) {
            grafo.addEdge(origenId, destinoId, distancia);
        } else {
            System.out.println("Ya existe una ruta de " + origenId + " a " + destinoId);
        }
    }

    public void eliminarRuta(int origenId, int destinoId) {
        grafo.removeEdge(origenId, destinoId);
    }

    public boolean existeRuta(int origenId, int destinoId) {
        return grafo.existsEdge(origenId, destinoId);
    }

    public void buscarRutas(int origenId, int destinoId, int maxParadas) {
        SetADT visitados = new DynamicSetADT();
        int[] camino = new int[MAX];
        camino[0] = origenId;
        System.out.println("Rutas de " + origenId + " a " + destinoId + " (max " + maxParadas + " paradas):");
        dfs(origenId, destinoId, maxParadas, visitados, camino, 1);
    }

    private void dfs(int actual, int destino, int maxParadas, SetADT visitados, int[] camino, int largo) {
        if (actual == destino) {
            imprimirCamino(camino, largo);
            return;
        }
        if (largo > maxParadas + 1) {
            return;
        }
        visitados.add(actual);
        for (int i = 0; i < cantTerminales; i++) {
            if (terminales[i] != null) {
                int vecino = terminales[i].getId();
                if (!visitados.exist(vecino) && grafo.existsEdge(actual, vecino)) {
                    camino[largo] = vecino;
                    dfs(vecino, destino, maxParadas, visitados, camino, largo + 1);
                }
            }
        }
        visitados.remove(actual);
    }

    private void imprimirCamino(int[] camino, int largo) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < largo; i++) {
            Terminal t = getTerminal(camino[i]);
            sb.append(t != null ? t.getCodigo() : camino[i]);
            if (i < largo - 1) sb.append(" -> ");
        }
        System.out.println(sb.toString());
    }

    public void listarTerminales() {
        for (int i = 0; i < cantTerminales; i++) {
            if (terminales[i] != null) {
                System.out.println(terminales[i].getTerminalString());
            }
        }
    }

    public Terminal getTerminal(int id) {
        for (int i = 0; i < cantTerminales; i++) {
            if (terminales[i] != null && terminales[i].getId() == id) {
                return terminales[i];
            }
        }
        return null;
    }

    public GraphADT getGrafo() {
        return grafo;
    }

    public void setGrafo(GraphADT grafo) {
        this.grafo = grafo;
    }

    public Terminal[] getTerminales() {
        return terminales;
    }

    public void setTerminales(Terminal[] terminales) {
        this.terminales = terminales;
    }

    public int getCantTerminales() {
        return cantTerminales;
    }

    public void setCantTerminales(int cantTerminales) {
        this.cantTerminales = cantTerminales;
    }
}
