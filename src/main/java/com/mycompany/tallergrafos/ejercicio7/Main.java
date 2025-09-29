package com.mycompany.tallergrafos.ejercicio7;

public class Main {
    public static void main(String[] args) {
        int V = 4;

        // Grafo dirigido: 0→1, 1→2, 2→0, 2→3
        int[][] grafo = {
            {0, 1, 0, 0}, // desde 0 a 1
            {0, 0, 1, 0}, // desde 1 a 2
            {1, 0, 0, 1}, // desde 2 a 0 y a 3
            {0, 0, 0, 0}  // desde 3 nada
        };

        Warshall.ejecutar(grafo);
    }
}
