package com.mycompany.tallergrafos.ejercicio6;

import java.util.*;

public class FloydWarshall {
    private static final int INF = 999999;

    public static void ejecutar(int[][] grafo) {
        int V = grafo.length;
        int[][] dist = new int[V][V];
        int[][] next = new int[V][V]; // para reconstruir caminos

        // Inicializar matrices
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                dist[i][j] = grafo[i][j];
                if (grafo[i][j] != INF && i != j) {
                    next[i][j] = j;
                } else {
                    next[i][j] = -1;
                }
            }
        }

        // Algoritmo de Floyd-Warshall
        for (int k = 0; k < V; k++) {
            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {
                    if (dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                        next[i][j] = next[i][k];
                    }
                }
            }
        }

        // Mostrar matriz de distancias
        System.out.println("\n--- Matriz de distancias (Floyd-Warshall) ---");
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                if (dist[i][j] == INF) {
                    System.out.print("INF ");
                } else {
                    System.out.print(dist[i][j] + " ");
                }
            }
            System.out.println();
        }

        // Mostrar camino mínimo de 0 → 3
        System.out.print("\nCamino mínimo de 0 → 3: ");
        imprimirCamino(0, 3, next);
        System.out.println(" | Distancia: " + dist[0][3]);
    }

    private static void imprimirCamino(int u, int v, int[][] next) {
        if (next[u][v] == -1) {
            System.out.print("No hay camino");
            return;
        }
        int actual = u;
        System.out.print(actual);
        while (actual != v) {
            actual = next[actual][v];
            System.out.print(" → " + actual);
        }
    }
}
