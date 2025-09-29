package com.mycompany.tallergrafos.ejercicio5;

public class Main {
    public static void main(String[] args) {
        Grafo grafo = new Grafo(5);

        grafo.agregarArista(0, 1, 10);
        grafo.agregarArista(0, 4, 3);
        grafo.agregarArista(1, 2, 2);
        grafo.agregarArista(1, 4, 4);
        grafo.agregarArista(2, 3, 9);
        grafo.agregarArista(3, 2, 7);
        grafo.agregarArista(4, 1, 1);
        grafo.agregarArista(4, 2, 8);
        grafo.agregarArista(4, 3, 2);

        Dijkstra.ejecutar(grafo, 0);
    }
}
