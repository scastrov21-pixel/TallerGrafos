package com.mycompany.tallergrafos.ejercicio2;

public class Main {
    public static void main(String[] args) {
        grafo grafo = new grafo(6);

        // Definimos las aristas
        grafo.agregarArista(0, 1, 6);
        grafo.agregarArista(0, 2, 1);
        grafo.agregarArista(0, 3, 5);
        grafo.agregarArista(1, 2, 2);
        grafo.agregarArista(1, 4, 5);
        grafo.agregarArista(2, 3, 2);
        grafo.agregarArista(2, 4, 6);
        grafo.agregarArista(3, 5, 4);
        grafo.agregarArista(4, 5, 3);

        // Prueba desde vértice 0
        Prim.ejecutar(grafo, 0);

        // Prueba desde vértice 2
        Prim.ejecutar(grafo, 2);
    }
}
