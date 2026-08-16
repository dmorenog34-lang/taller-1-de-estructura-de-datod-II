import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class GrafoLista {

    private HashMap<String, List<String>> grafo;

    public GrafoLista() {
        grafo = new HashMap<>();
    }

    // Agrega un vertice al grafo
    public void agregarVertice(String vertice) {
        if (!grafo.containsKey(vertice)) {
            grafo.put(vertice, new ArrayList<>());
        }
    }

    // Agrega una arista no dirigida
    public void agregarArista(String v1, String v2) {
        if (!grafo.containsKey(v1)) {
            agregarVertice(v1);
        }
        if (!grafo.containsKey(v2)) {
            agregarVertice(v2);
        }

        grafo.get(v1).add(v2);
        grafo.get(v2).add(v1);
    }

    // Muestra cada vertice con su lista de adyacencia
    public void mostrarGrafo() {
        System.out.println("LISTA DE ADYACENCIA");

        for (Map.Entry<String, List<String>> entrada : grafo.entrySet()) {
            System.out.println(entrada.getKey() + " -> " + entrada.getValue());
        }
    }

    // Devuelve el grado de un vertice
    public int obtenerGrado(String vertice) {
        if (!grafo.containsKey(vertice)) {
            return 0;
        }

        return grafo.get(vertice).size();
    }

    public static void main(String[] args) {

        GrafoLista grafo = new GrafoLista();

        // Agregar vertices
        grafo.agregarVertice("X");
        grafo.agregarVertice("Y");
        grafo.agregarVertice("Z");
        grafo.agregarVertice("W");

        // Aristas del ejercicio
        grafo.agregarArista("X", "Y");
        grafo.agregarArista("Y", "Z");
        grafo.agregarArista("Z", "W");
        grafo.agregarArista("W", "X");
        grafo.agregarArista("Y", "W");

        // Mostrar el grafo
        grafo.mostrarGrafo();

        // Mostrar el grado de Y
        System.out.println();
        System.out.println("Grado del vertice Y: " + grafo.obtenerGrado("Y"));
    }
}
