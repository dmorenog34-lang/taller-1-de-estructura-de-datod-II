public class GrafoMatriz {

    private int[] vertices;
    private int[][] matriz;
    private int cantidadVertices;

    public GrafoMatriz(int cantidadMaxima) {
        vertices = new int[cantidadMaxima];
        matriz = new int[cantidadMaxima][cantidadMaxima];
        cantidadVertices = 0;
    }

    // Agrega un vertice al grafo
    public void agregarVertice(int vertice) {
        if (cantidadVertices < vertices.length) {
            vertices[cantidadVertices] = vertice;
            cantidadVertices++;
        }
    }

    // Agrega una arista no dirigida
    public void agregarArista(int v1, int v2) {
        int i = buscarVertice(v1);
        int j = buscarVertice(v2);

        if (i != -1 && j != -1) {
            matriz[i][j] = 1;
            matriz[j][i] = 1;
        }
    }

    // Verifica si existe una arista
    public boolean existeArista(int v1, int v2) {
        int i = buscarVertice(v1);
        int j = buscarVertice(v2);

        if (i == -1 || j == -1) {
            return false;
        }

        return matriz[i][j] == 1;
    }

    // Busca la posicion de un vertice
    private int buscarVertice(int vertice) {
        for (int i = 0; i < cantidadVertices; i++) {
            if (vertices[i] == vertice) {
                return i;
            }
        }
        return -1;
    }

    // Muestra la matriz de adyacencia
    public void mostrarMatriz() {
        System.out.println("MATRIZ DE ADYACENCIA");
        System.out.print("    ");

        for (int i = 0; i < cantidadVertices; i++) {
            System.out.print(vertices[i] + " ");
        }

        System.out.println();

        for (int i = 0; i < cantidadVertices; i++) {
            System.out.print(vertices[i] + " | ");

            for (int j = 0; j < cantidadVertices; j++) {
                System.out.print(matriz[i][j] + " ");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        GrafoMatriz grafo = new GrafoMatriz(4);

        // Agregar vertices
        grafo.agregarVertice(1);
        grafo.agregarVertice(2);
        grafo.agregarVertice(3);
        grafo.agregarVertice(4);

        // Agregar las aristas del ejercicio
        grafo.agregarArista(1, 2);
        grafo.agregarArista(2, 3);
        grafo.agregarArista(3, 4);
        grafo.agregarArista(4, 1);
        grafo.agregarArista(1, 3);

        // Mostrar matriz
        grafo.mostrarMatriz();

        // Probar existeArista(2, 4)
        System.out.println();
        System.out.println("¿Existe una arista entre 2 y 4? "
                + grafo.existeArista(2, 4));
    }
}
