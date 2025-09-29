package com.mycompany.tallergrafos.ejercicio4;

public class Main {
    public static void main(String[] args) {
        Grafo grafo = new Grafo(6);

        // Definimos el grafo no ponderado
        grafo.agregarArista(0, 1);
        grafo.agregarArista(0, 2);
        grafo.agregarArista(1, 3);
        grafo.agregarArista(2, 3);
        grafo.agregarArista(3, 4);
        grafo.agregarArista(4, 5);

        int origen = 0;
        int destino = 5;

        BFS.caminoMasCorto(grafo, origen, destino);
    }
}
