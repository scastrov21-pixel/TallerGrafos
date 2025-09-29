package com.mycompany.tallergrafos.ejercicio1;

public class Main {
    public static void main(String[] args) {
        // Grafo con 6 vértices
        Grafo grafo = new Grafo(6);

        // Agregar aristas
        grafo.agregarArista(0, 1, 6);
        grafo.agregarArista(0, 2, 1);
        grafo.agregarArista(0, 3, 5);
        grafo.agregarArista(1, 2, 2);
        grafo.agregarArista(1, 4, 5);
        grafo.agregarArista(2, 3, 2);
        grafo.agregarArista(2, 4, 6);
        grafo.agregarArista(3, 5, 4);
        grafo.agregarArista(4, 5, 3);

        // Aquí llamaremos a Prim y Kruskal
        System.out.println("Ejecutando Prim...");   
        Prim.ejecutar(grafo, 0);

        System.out.println("\nEjecutando Kruskal...");
        Kruskal.ejecutar(grafo);
    }
}
