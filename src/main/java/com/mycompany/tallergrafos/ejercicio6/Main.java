package com.mycompany.tallergrafos.ejercicio6;

public class Main {
    public static void main(String[] args) {
        int INF = 999999;
        int V = 5;

        int[][] grafo = {
            {0, 10, INF, INF, 3},
            {INF, 0, 2, INF, 4},
            {INF, INF, 0, 9, INF},
            {INF, INF, 7, 0, INF},
            {INF, 1, 8, 2, 0}
        };

        FloydWarshall.ejecutar(grafo);
    }
}
